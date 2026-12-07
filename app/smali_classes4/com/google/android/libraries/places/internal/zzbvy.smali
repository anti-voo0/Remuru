.class public final Lcom/google/android/libraries/places/internal/zzbvy;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Ljava/io/Closeable;
.implements Lcom/google/android/libraries/places/internal/zzbpv;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation build Lub/c;
.end annotation


# instance fields
.field private zza:Lcom/google/android/libraries/places/internal/zzbvv;

.field private zzb:I

.field private final zzc:Lcom/google/android/libraries/places/internal/zzbzr;

.field private final zzd:Lcom/google/android/libraries/places/internal/zzcaa;

.field private zze:Lcom/google/android/libraries/places/internal/zzbjs;

.field private zzf:I

.field private zzg:Z

.field private zzh:Lcom/google/android/libraries/places/internal/zzbpp;

.field private zzi:Lcom/google/android/libraries/places/internal/zzbpp;

.field private zzj:J

.field private zzk:Z

.field private zzl:I

.field private zzm:I

.field private zzn:Z

.field private volatile zzo:Z

.field private zzp:I


# direct methods
.method public constructor <init>(Lcom/google/android/libraries/places/internal/zzbvv;Lcom/google/android/libraries/places/internal/zzbjs;ILcom/google/android/libraries/places/internal/zzbzr;Lcom/google/android/libraries/places/internal/zzcaa;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzp:I

    .line 7
    const/4 v0, 0x5

    .line 8
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzf:I

    .line 10
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbpp;

    .line 12
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbpp;-><init>()V

    .line 15
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzk:Z

    .line 20
    const/4 v1, -0x1

    .line 21
    iput v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzl:I

    .line 23
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzn:Z

    .line 25
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzo:Z

    .line 27
    const-string v0, "sink"

    .line 29
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbvv;

    .line 34
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zza:Lcom/google/android/libraries/places/internal/zzbvv;

    .line 36
    const-string p1, "decompressor"

    .line 38
    invoke-static {p2, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    check-cast p2, Lcom/google/android/libraries/places/internal/zzbjs;

    .line 43
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zze:Lcom/google/android/libraries/places/internal/zzbjs;

    .line 45
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzb:I

    .line 47
    const-string p1, "statsTraceCtx"

    .line 49
    invoke-static {p4, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    iput-object p4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzc:Lcom/google/android/libraries/places/internal/zzbzr;

    .line 54
    const-string p1, "transportTracer"

    .line 56
    invoke-static {p5, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    iput-object p5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzd:Lcom/google/android/libraries/places/internal/zzcaa;

    .line 61
    return-void
.end method

.method private final zzh()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbpp;->zzf()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method private final zzi()V
    .locals 13

    .prologue
    .line 1
    const-string v0, "Invalid state: "

    .line 3
    iget-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzk:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzk:Z

    .line 11
    :goto_0
    const/4 v2, 0x0

    .line 12
    :try_start_0
    iget-wide v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzj:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    const-wide/16 v5, 0x0

    .line 16
    cmp-long v3, v3, v5

    .line 18
    if-lez v3, :cond_10

    .line 20
    const/4 v3, 0x2

    .line 21
    :try_start_1
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 23
    if-nez v4, :cond_1

    .line 25
    new-instance v4, Lcom/google/android/libraries/places/internal/zzbpp;

    .line 27
    invoke-direct {v4}, Lcom/google/android/libraries/places/internal/zzbpp;-><init>()V

    .line 30
    iput-object v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    :cond_1
    move v4, v2

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_6

    .line 37
    :goto_1
    :try_start_2
    iget v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzf:I

    .line 39
    iget-object v6, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 41
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzbpp;->zzf()I

    .line 44
    move-result v6

    .line 45
    sub-int/2addr v5, v6

    .line 46
    if-lez v5, :cond_3

    .line 48
    iget-object v6, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 50
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzbpp;->zzf()I

    .line 53
    move-result v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 54
    if-nez v6, :cond_2

    .line 56
    if-lez v4, :cond_10

    .line 58
    :try_start_3
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zza:Lcom/google/android/libraries/places/internal/zzbvv;

    .line 60
    invoke-interface {v0, v4}, Lcom/google/android/libraries/places/internal/zzbvv;->zzD(I)V

    .line 63
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzp:I

    .line 65
    if-ne v0, v3, :cond_10

    .line 67
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzc:Lcom/google/android/libraries/places/internal/zzbzr;

    .line 69
    int-to-long v5, v4

    .line 70
    invoke-virtual {v0, v5, v6}, Lcom/google/android/libraries/places/internal/zzbzr;->zzm(J)V

    .line 73
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I

    .line 75
    add-int/2addr v0, v4

    .line 76
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 78
    goto/16 :goto_8

    .line 80
    :catchall_1
    move-exception v0

    .line 81
    goto/16 :goto_9

    .line 83
    :cond_2
    :try_start_4
    iget-object v6, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 85
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzbpp;->zzf()I

    .line 88
    move-result v6

    .line 89
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 92
    move-result v5

    .line 93
    add-int/2addr v4, v5

    .line 94
    iget-object v6, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 96
    iget-object v7, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 98
    invoke-virtual {v7, v5}, Lcom/google/android/libraries/places/internal/zzbpp;->zzl(I)Lcom/google/android/libraries/places/internal/zzbxf;

    .line 101
    move-result-object v5

    .line 102
    invoke-virtual {v6, v5}, Lcom/google/android/libraries/places/internal/zzbpp;->zze(Lcom/google/android/libraries/places/internal/zzbxf;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 105
    goto :goto_1

    .line 106
    :catchall_2
    move-exception v0

    .line 107
    goto/16 :goto_7

    .line 109
    :cond_3
    if-lez v4, :cond_4

    .line 111
    :try_start_5
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zza:Lcom/google/android/libraries/places/internal/zzbvv;

    .line 113
    invoke-interface {v5, v4}, Lcom/google/android/libraries/places/internal/zzbvv;->zzD(I)V

    .line 116
    iget v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzp:I

    .line 118
    if-ne v5, v3, :cond_4

    .line 120
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzc:Lcom/google/android/libraries/places/internal/zzbzr;

    .line 122
    int-to-long v6, v4

    .line 123
    invoke-virtual {v5, v6, v7}, Lcom/google/android/libraries/places/internal/zzbzr;->zzm(J)V

    .line 126
    iget v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I

    .line 128
    add-int/2addr v5, v4

    .line 129
    iput v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I

    .line 131
    :cond_4
    iget v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzp:I

    .line 133
    add-int/lit8 v5, v4, -0x1

    .line 135
    const/4 v6, 0x0

    .line 136
    if-eqz v4, :cond_e

    .line 138
    if-eqz v5, :cond_a

    .line 140
    if-eq v5, v1, :cond_6

    .line 142
    new-instance v3, Ljava/lang/AssertionError;

    .line 144
    if-eq v4, v1, :cond_5

    .line 146
    const-string v1, "BODY"

    .line 148
    goto :goto_2

    .line 149
    :cond_5
    const-string v1, "HEADER"

    .line 151
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 154
    move-result v4

    .line 155
    add-int/lit8 v4, v4, 0xf

    .line 157
    new-instance v5, Ljava/lang/StringBuilder;

    .line 159
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 162
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    move-result-object v0

    .line 172
    invoke-direct {v3, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 175
    throw v3

    .line 176
    :cond_6
    iget-object v7, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzc:Lcom/google/android/libraries/places/internal/zzbzr;

    .line 178
    iget v8, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzl:I

    .line 180
    iget v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I

    .line 182
    int-to-long v9, v3

    .line 183
    iget-boolean v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzg:Z

    .line 185
    const-wide/16 v4, -0x1

    .line 187
    if-eq v1, v3, :cond_7

    .line 189
    move-wide v11, v9

    .line 190
    goto :goto_3

    .line 191
    :cond_7
    move-wide v11, v4

    .line 192
    :goto_3
    invoke-virtual/range {v7 .. v12}, Lcom/google/android/libraries/places/internal/zzbzr;->zzi(IJJ)V

    .line 195
    iput v2, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I

    .line 197
    iget-boolean v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzg:Z

    .line 199
    if-eqz v3, :cond_9

    .line 201
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zze:Lcom/google/android/libraries/places/internal/zzbjs;

    .line 203
    sget-object v8, Lcom/google/android/libraries/places/internal/zzbjd;->zza:Lcom/google/android/libraries/places/internal/zzbje;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 205
    if-eq v3, v8, :cond_8

    .line 207
    :try_start_6
    iget-object v8, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 209
    sget v9, Lcom/google/android/libraries/places/internal/zzbxi;->zza:I

    .line 211
    new-instance v9, Lcom/google/android/libraries/places/internal/zzbxg;

    .line 213
    invoke-direct {v9, v8}, Lcom/google/android/libraries/places/internal/zzbxg;-><init>(Lcom/google/android/libraries/places/internal/zzbxf;)V

    .line 216
    invoke-interface {v3, v9}, Lcom/google/android/libraries/places/internal/zzbjs;->zzc(Ljava/io/InputStream;)Ljava/io/InputStream;

    .line 219
    move-result-object v3

    .line 220
    new-instance v8, Lcom/google/android/libraries/places/internal/zzbvx;

    .line 222
    iget v9, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzb:I

    .line 224
    invoke-direct {v8, v3, v9, v7}, Lcom/google/android/libraries/places/internal/zzbvx;-><init>(Ljava/io/InputStream;ILcom/google/android/libraries/places/internal/zzbzr;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 227
    goto :goto_4

    .line 228
    :catch_0
    move-exception v0

    .line 229
    :try_start_7
    new-instance v1, Ljava/lang/RuntimeException;

    .line 231
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 234
    throw v1

    .line 235
    :cond_8
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbng;->zzh:Lcom/google/android/libraries/places/internal/zzbng;

    .line 237
    const-string v1, "Can\'t decode compressed gRPC message as compression not configured"

    .line 239
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 242
    move-result-object v0

    .line 243
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 245
    invoke-direct {v1, v0, v6}, Lcom/google/android/libraries/places/internal/zzbnj;-><init>(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 248
    throw v1

    .line 249
    :cond_9
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 251
    invoke-virtual {v3}, Lcom/google/android/libraries/places/internal/zzbpp;->zzf()I

    .line 254
    move-result v3

    .line 255
    int-to-long v8, v3

    .line 256
    invoke-virtual {v7, v8, v9}, Lcom/google/android/libraries/places/internal/zzbzr;->zzl(J)V

    .line 259
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 261
    sget v7, Lcom/google/android/libraries/places/internal/zzbxi;->zza:I

    .line 263
    new-instance v8, Lcom/google/android/libraries/places/internal/zzbxg;

    .line 265
    invoke-direct {v8, v3}, Lcom/google/android/libraries/places/internal/zzbxg;-><init>(Lcom/google/android/libraries/places/internal/zzbxf;)V

    .line 268
    :goto_4
    iput-object v6, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 270
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zza:Lcom/google/android/libraries/places/internal/zzbvv;

    .line 272
    new-instance v7, Lcom/google/android/libraries/places/internal/zzbvw;

    .line 274
    invoke-direct {v7, v8, v6}, Lcom/google/android/libraries/places/internal/zzbvw;-><init>(Ljava/io/InputStream;[B)V

    .line 277
    invoke-interface {v3, v7}, Lcom/google/android/libraries/places/internal/zzbvv;->zzn(Lcom/google/android/libraries/places/internal/zzbzt;)V

    .line 280
    iput v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzp:I

    .line 282
    const/4 v3, 0x5

    .line 283
    iput v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzf:I

    .line 285
    iget-wide v6, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzj:J

    .line 287
    add-long/2addr v6, v4

    .line 288
    iput-wide v6, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzj:J

    .line 290
    goto/16 :goto_0

    .line 292
    :cond_a
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 294
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbpp;->zzg()I

    .line 297
    move-result v4

    .line 298
    and-int/lit16 v5, v4, 0xfe

    .line 300
    if-nez v5, :cond_d

    .line 302
    and-int/lit8 v4, v4, 0x1

    .line 304
    if-eq v1, v4, :cond_b

    .line 306
    move v4, v2

    .line 307
    goto :goto_5

    .line 308
    :cond_b
    move v4, v1

    .line 309
    :goto_5
    iput-boolean v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzg:Z

    .line 311
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 313
    const/4 v5, 0x4

    .line 314
    invoke-virtual {v4, v5}, Lcom/google/android/libraries/places/internal/zzbny;->zzd(I)V

    .line 317
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzbxf;->zzg()I

    .line 320
    move-result v5

    .line 321
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzbxf;->zzg()I

    .line 324
    move-result v7

    .line 325
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzbxf;->zzg()I

    .line 328
    move-result v8

    .line 329
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzbxf;->zzg()I

    .line 332
    move-result v4

    .line 333
    shl-int/lit8 v5, v5, 0x18

    .line 335
    shl-int/lit8 v7, v7, 0x10

    .line 337
    shl-int/lit8 v8, v8, 0x8

    .line 339
    or-int/2addr v5, v7

    .line 340
    or-int/2addr v5, v8

    .line 341
    or-int/2addr v4, v5

    .line 342
    iput v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzf:I

    .line 344
    if-ltz v4, :cond_c

    .line 346
    iget v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzb:I

    .line 348
    if-gt v4, v5, :cond_c

    .line 350
    iget v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzl:I

    .line 352
    add-int/2addr v4, v1

    .line 353
    iput v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzl:I

    .line 355
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzc:Lcom/google/android/libraries/places/internal/zzbzr;

    .line 357
    invoke-virtual {v5, v4}, Lcom/google/android/libraries/places/internal/zzbzr;->zzg(I)V

    .line 360
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzd:Lcom/google/android/libraries/places/internal/zzcaa;

    .line 362
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzcaa;->zzd()V

    .line 365
    iput v3, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzp:I

    .line 367
    goto/16 :goto_0

    .line 369
    :cond_c
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbng;->zzf:Lcom/google/android/libraries/places/internal/zzbng;

    .line 371
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 373
    const-string v3, "gRPC message exceeds maximum size %d: %d"

    .line 375
    iget v4, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzb:I

    .line 377
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 380
    move-result-object v4

    .line 381
    iget v5, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzf:I

    .line 383
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 386
    move-result-object v5

    .line 387
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    .line 390
    move-result-object v4

    .line 391
    invoke-static {v1, v3, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 394
    move-result-object v1

    .line 395
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 398
    move-result-object v0

    .line 399
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 401
    invoke-direct {v1, v0, v6}, Lcom/google/android/libraries/places/internal/zzbnj;-><init>(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 404
    throw v1

    .line 405
    :cond_d
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbng;->zzh:Lcom/google/android/libraries/places/internal/zzbng;

    .line 407
    const-string v1, "gRPC frame header malformed: reserved bits not zero"

    .line 409
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 412
    move-result-object v0

    .line 413
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 415
    invoke-direct {v1, v0, v6}, Lcom/google/android/libraries/places/internal/zzbnj;-><init>(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 418
    throw v1

    .line 419
    :cond_e
    throw v6

    .line 420
    :goto_6
    move v4, v2

    .line 421
    :goto_7
    if-lez v4, :cond_f

    .line 423
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zza:Lcom/google/android/libraries/places/internal/zzbvv;

    .line 425
    invoke-interface {v1, v4}, Lcom/google/android/libraries/places/internal/zzbvv;->zzD(I)V

    .line 428
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzp:I

    .line 430
    if-ne v1, v3, :cond_f

    .line 432
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzc:Lcom/google/android/libraries/places/internal/zzbzr;

    .line 434
    int-to-long v5, v4

    .line 435
    invoke-virtual {v1, v5, v6}, Lcom/google/android/libraries/places/internal/zzbzr;->zzm(J)V

    .line 438
    iget v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I

    .line 440
    add-int/2addr v1, v4

    .line 441
    iput v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzm:I

    .line 443
    :cond_f
    throw v0

    .line 444
    :cond_10
    :goto_8
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzn:Z

    .line 446
    if-eqz v0, :cond_11

    .line 448
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzh()Z

    .line 451
    move-result v0

    .line 452
    if-eqz v0, :cond_11

    .line 454
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 457
    :cond_11
    iput-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzk:Z

    .line 459
    return-void

    .line 460
    :goto_9
    iput-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzk:Z

    .line 462
    throw v0
.end method


# virtual methods
.method public final close()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzg()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbpp;->zzf()I

    .line 16
    move-result v0

    .line 17
    if-lez v0, :cond_1

    .line 19
    const/4 v1, 0x1

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :try_start_0
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 23
    if-eqz v2, :cond_2

    .line 25
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbpp;->close()V

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    :goto_0
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 33
    if-eqz v2, :cond_3

    .line 35
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbpp;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    :cond_3
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 40
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 42
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zza:Lcom/google/android/libraries/places/internal/zzbvv;

    .line 44
    invoke-interface {v0, v1}, Lcom/google/android/libraries/places/internal/zzbvv;->zzb(Z)V

    .line 47
    return-void

    .line 48
    :goto_1
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 50
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzh:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 52
    throw v1
.end method

.method public final zza(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzb:I

    .line 3
    return-void
.end method

.method public final zzb(Lcom/google/android/libraries/places/internal/zzbjs;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "Can\'t pass an empty decompressor"

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbjs;

    .line 8
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zze:Lcom/google/android/libraries/places/internal/zzbjs;

    .line 10
    return-void
.end method

.method public final zzc(I)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzg()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzj:J

    .line 10
    int-to-long v2, p1

    .line 11
    add-long/2addr v0, v2

    .line 12
    iput-wide v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzj:J

    .line 14
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzi()V

    .line 17
    return-void
.end method

.method public final zzd(Lcom/google/android/libraries/places/internal/zzbxf;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    const/4 v0, 0x1

    .line 7
    :try_start_0
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzg()Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 13
    iget-boolean v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzn:Z

    .line 15
    if-eqz v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 20
    invoke-virtual {v1, p1}, Lcom/google/android/libraries/places/internal/zzbpp;->zze(Lcom/google/android/libraries/places/internal/zzbxf;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    :try_start_1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzi()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    const/4 v1, 0x0

    .line 29
    move v2, v1

    .line 30
    move-object v1, v0

    .line 31
    move v0, v2

    .line 32
    goto :goto_1

    .line 33
    :catchall_1
    move-exception v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    invoke-interface {p1}, Lcom/google/android/libraries/places/internal/zzbxf;->close()V

    .line 38
    return-void

    .line 39
    :goto_1
    if-eqz v0, :cond_2

    .line 41
    invoke-interface {p1}, Lcom/google/android/libraries/places/internal/zzbxf;->close()V

    .line 44
    :cond_2
    throw v1
.end method

.method public final zze()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzg()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->zzh()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzbvy;->close()V

    .line 17
    return-void

    .line 18
    :cond_1
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzn:Z

    .line 21
    return-void
.end method

.method final zzf(Lcom/google/android/libraries/places/internal/zzbvv;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zza:Lcom/google/android/libraries/places/internal/zzbvv;

    .line 3
    return-void
.end method

.method public final zzg()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvy;->zzi:Lcom/google/android/libraries/places/internal/zzbpp;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method
