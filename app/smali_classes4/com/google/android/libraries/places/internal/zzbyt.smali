.class final Lcom/google/android/libraries/places/internal/zzbyt;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbpe;


# instance fields
.field final zza:Lcom/google/android/libraries/places/internal/zzbyu;

.field final synthetic zzb:Lcom/google/android/libraries/places/internal/zzbyw;


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzbyw;Lcom/google/android/libraries/places/internal/zzbyu;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 11
    return-void
.end method

.method private static final zze(Lcom/google/android/libraries/places/internal/zzbma;)Ljava/lang/Integer;
    .locals 1
    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbyw;->zzf:Lcom/google/android/libraries/places/internal/zzblw;

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/libraries/places/internal/zzbma;->zzb(Lcom/google/android/libraries/places/internal/zzblw;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 9
    if-eqz p0, :cond_0

    .line 11
    :try_start_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 14
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object p0

    .line 16
    :catch_0
    const/4 p0, -0x1

    .line 17
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final zza(Lcom/google/android/libraries/places/internal/zzbma;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 3
    iget v1, v0, Lcom/google/android/libraries/places/internal/zzbyu;->zzd:I

    .line 5
    if-lez v1, :cond_0

    .line 7
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbyw;->zze:Lcom/google/android/libraries/places/internal/zzblw;

    .line 9
    invoke-virtual {p1, v2}, Lcom/google/android/libraries/places/internal/zzbma;->zzd(Lcom/google/android/libraries/places/internal/zzblw;)V

    .line 12
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v2, v1}, Lcom/google/android/libraries/places/internal/zzbma;->zzc(Lcom/google/android/libraries/places/internal/zzblw;Ljava/lang/Object;)V

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzp(Lcom/google/android/libraries/places/internal/zzbyu;)V

    .line 24
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 27
    move-result-object v2

    .line 28
    iget-object v2, v2, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 30
    if-ne v2, v0, :cond_4

    .line 32
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbyw;->zzO()Lcom/google/android/libraries/places/internal/zzbyv;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_3

    .line 38
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbyw;->zzO()Lcom/google/android/libraries/places/internal/zzbyv;

    .line 41
    move-result-object v0

    .line 42
    :cond_1
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zzbyv;->zzd:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 44
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 47
    move-result v3

    .line 48
    iget v4, v0, Lcom/google/android/libraries/places/internal/zzbyv;->zza:I

    .line 50
    if-ne v3, v4, :cond_2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget v5, v0, Lcom/google/android/libraries/places/internal/zzbyv;->zzc:I

    .line 55
    add-int/2addr v5, v3

    .line 56
    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    .line 59
    move-result v4

    .line 60
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_1

    .line 66
    :cond_3
    :goto_0
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzbyw;->zzF()Ljava/util/concurrent/Executor;

    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbym;

    .line 72
    invoke-direct {v1, p0, p1}, Lcom/google/android/libraries/places/internal/zzbym;-><init>(Lcom/google/android/libraries/places/internal/zzbyt;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 75
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbno;

    .line 77
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbno;->zzb(Ljava/lang/Runnable;)V

    .line 80
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbno;->zza()V

    .line 83
    :cond_4
    return-void
.end method

.method public final zzb(Lcom/google/android/libraries/places/internal/zzbzt;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 6
    move-result-object v1

    .line 7
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    const-string v3, "Headers should be received prior to messages."

    .line 16
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 19
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 21
    if-eq v1, v2, :cond_1

    .line 23
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzbsq;->zzg(Lcom/google/android/libraries/places/internal/zzbzt;)V

    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzF()Ljava/util/concurrent/Executor;

    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbyr;

    .line 33
    invoke-direct {v1, p0, p1}, Lcom/google/android/libraries/places/internal/zzbyr;-><init>(Lcom/google/android/libraries/places/internal/zzbyt;Lcom/google/android/libraries/places/internal/zzbzt;)V

    .line 36
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbno;

    .line 38
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbno;->zzb(Ljava/lang/Runnable;)V

    .line 41
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbno;->zza()V

    .line 44
    return-void
.end method

.method public final zzc(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;Lcom/google/android/libraries/places/internal/zzbma;)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    iget-object v4, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 11
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzK()Ljava/lang/Object;

    .line 14
    move-result-object v5

    .line 15
    monitor-enter v5

    .line 16
    :try_start_0
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 19
    move-result-object v6

    .line 20
    iget-object v7, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 22
    const/4 v8, 0x1

    .line 23
    iput-boolean v8, v7, Lcom/google/android/libraries/places/internal/zzbyu;->zzb:Z

    .line 25
    iget-object v9, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzc:Ljava/util/Collection;

    .line 27
    invoke-interface {v9, v7}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 30
    move-result v10

    .line 31
    if-eqz v10, :cond_0

    .line 33
    new-instance v10, Ljava/util/ArrayList;

    .line 35
    invoke-direct {v10, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 38
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 41
    invoke-static {v10}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    .line 44
    move-result-object v13

    .line 45
    new-instance v11, Lcom/google/android/libraries/places/internal/zzbyl;

    .line 47
    iget-object v12, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzb:Ljava/util/List;

    .line 49
    iget-object v14, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzd:Ljava/util/Collection;

    .line 51
    iget-object v15, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 53
    iget-boolean v7, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzg:Z

    .line 55
    iget-boolean v9, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zza:Z

    .line 57
    iget-boolean v10, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzh:Z

    .line 59
    iget v6, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zze:I

    .line 61
    move/from16 v19, v6

    .line 63
    move/from16 v16, v7

    .line 65
    move/from16 v17, v9

    .line 67
    move/from16 v18, v10

    .line 69
    invoke-direct/range {v11 .. v19}, Lcom/google/android/libraries/places/internal/zzbyl;-><init>(Ljava/util/List;Ljava/util/Collection;Ljava/util/Collection;Lcom/google/android/libraries/places/internal/zzbyu;ZZZI)V

    .line 72
    move-object v6, v11

    .line 73
    goto :goto_0

    .line 74
    :catchall_0
    move-exception v0

    .line 75
    goto/16 :goto_d

    .line 77
    :cond_0
    :goto_0
    invoke-virtual {v4, v6}, Lcom/google/android/libraries/places/internal/zzbyw;->zzR(Lcom/google/android/libraries/places/internal/zzbyl;)V

    .line 80
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzP()Lcom/google/android/libraries/places/internal/zzbsw;

    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzg()Lcom/google/android/libraries/places/internal/zzbnd;

    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v4, v6}, Lcom/google/android/libraries/places/internal/zzbsw;->zza(Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzbsw;

    .line 91
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    iget-object v4, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 94
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzU()Ljava/util/concurrent/atomic/AtomicInteger;

    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 101
    move-result v5

    .line 102
    const/high16 v6, -0x80000000

    .line 104
    if-ne v5, v6, :cond_1

    .line 106
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzF()Ljava/util/concurrent/Executor;

    .line 109
    move-result-object v0

    .line 110
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbyp;

    .line 112
    invoke-direct {v2, v1}, Lcom/google/android/libraries/places/internal/zzbyp;-><init>(Lcom/google/android/libraries/places/internal/zzbyt;)V

    .line 115
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbno;

    .line 117
    invoke-virtual {v0, v2}, Lcom/google/android/libraries/places/internal/zzbno;->zzb(Ljava/lang/Runnable;)V

    .line 120
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbno;->zza()V

    .line 123
    return-void

    .line 124
    :cond_1
    iget-object v5, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 126
    iget-boolean v6, v5, Lcom/google/android/libraries/places/internal/zzbyu;->zzc:Z

    .line 128
    if-eqz v6, :cond_2

    .line 130
    invoke-virtual {v4, v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzp(Lcom/google/android/libraries/places/internal/zzbyu;)V

    .line 133
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 136
    move-result-object v6

    .line 137
    iget-object v6, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 139
    if-ne v6, v5, :cond_16

    .line 141
    invoke-virtual {v4, v0, v2, v3}, Lcom/google/android/libraries/places/internal/zzbyw;->zzB(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 144
    return-void

    .line 145
    :cond_2
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbpd;->zzd:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 147
    if-ne v2, v6, :cond_3

    .line 149
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzT()Ljava/util/concurrent/atomic/AtomicInteger;

    .line 152
    move-result-object v7

    .line 153
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 156
    move-result v7

    .line 157
    const/16 v9, 0x3e8

    .line 159
    if-le v7, v9, :cond_3

    .line 161
    iget-object v4, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 163
    iget-object v5, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 165
    invoke-virtual {v4, v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzp(Lcom/google/android/libraries/places/internal/zzbyu;)V

    .line 168
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 171
    move-result-object v6

    .line 172
    iget-object v6, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 174
    if-ne v6, v5, :cond_16

    .line 176
    sget-object v5, Lcom/google/android/libraries/places/internal/zzbng;->zzh:Lcom/google/android/libraries/places/internal/zzbng;

    .line 178
    const-string v6, "Too many transparent retries. Might be a bug in gRPC"

    .line 180
    invoke-virtual {v5, v6}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 183
    move-result-object v5

    .line 184
    new-instance v6, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 186
    const/4 v7, 0x0

    .line 187
    invoke-direct {v6, v0, v7}, Lcom/google/android/libraries/places/internal/zzbnj;-><init>(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 190
    invoke-virtual {v5, v6}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {v4, v0, v2, v3}, Lcom/google/android/libraries/places/internal/zzbyw;->zzB(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 197
    return-void

    .line 198
    :cond_3
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 201
    move-result-object v7

    .line 202
    iget-object v7, v7, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 204
    if-nez v7, :cond_15

    .line 206
    if-eq v2, v6, :cond_13

    .line 208
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbpd;->zzb:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 210
    const/4 v7, 0x0

    .line 211
    if-ne v2, v6, :cond_4

    .line 213
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzS()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 216
    move-result-object v6

    .line 217
    invoke-virtual {v6, v7, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 220
    move-result v6

    .line 221
    if-eqz v6, :cond_4

    .line 223
    goto/16 :goto_a

    .line 225
    :cond_4
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbpd;->zzc:Lcom/google/android/libraries/places/internal/zzbpd;

    .line 227
    if-ne v2, v6, :cond_5

    .line 229
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzJ()Z

    .line 232
    move-result v5

    .line 233
    if-eqz v5, :cond_15

    .line 235
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzA()V

    .line 238
    goto/16 :goto_c

    .line 240
    :cond_5
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzS()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 243
    move-result-object v6

    .line 244
    invoke-virtual {v6, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 247
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzJ()Z

    .line 250
    move-result v6

    .line 251
    if-eqz v6, :cond_d

    .line 253
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzbyt;->zze(Lcom/google/android/libraries/places/internal/zzbma;)Ljava/lang/Integer;

    .line 256
    move-result-object v4

    .line 257
    iget-object v5, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 259
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzI()Lcom/google/android/libraries/places/internal/zzbsr;

    .line 262
    move-result-object v6

    .line 263
    iget-object v6, v6, Lcom/google/android/libraries/places/internal/zzbsr;->zzc:Ljava/util/Set;

    .line 265
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzg()Lcom/google/android/libraries/places/internal/zzbnd;

    .line 268
    move-result-object v9

    .line 269
    invoke-interface {v6, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 272
    move-result v6

    .line 273
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzO()Lcom/google/android/libraries/places/internal/zzbyv;

    .line 276
    move-result-object v9

    .line 277
    if-eqz v9, :cond_6

    .line 279
    if-nez v6, :cond_7

    .line 281
    if-eqz v4, :cond_6

    .line 283
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 286
    move-result v9

    .line 287
    if-gez v9, :cond_6

    .line 289
    goto :goto_1

    .line 290
    :cond_6
    move v9, v7

    .line 291
    goto :goto_2

    .line 292
    :cond_7
    :goto_1
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzO()Lcom/google/android/libraries/places/internal/zzbyv;

    .line 295
    move-result-object v9

    .line 296
    invoke-virtual {v9}, Lcom/google/android/libraries/places/internal/zzbyv;->zzb()Z

    .line 299
    move-result v9

    .line 300
    xor-int/2addr v9, v8

    .line 301
    :goto_2
    if-eqz v6, :cond_8

    .line 303
    if-nez v9, :cond_8

    .line 305
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzj()Z

    .line 308
    move-result v10

    .line 309
    if-nez v10, :cond_8

    .line 311
    if-eqz v4, :cond_8

    .line 313
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 316
    move-result v10

    .line 317
    if-lez v10, :cond_8

    .line 319
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    move-result-object v4

    .line 323
    :cond_8
    if-eqz v6, :cond_9

    .line 325
    if-nez v9, :cond_9

    .line 327
    goto :goto_3

    .line 328
    :cond_9
    move v8, v7

    .line 329
    :goto_3
    if-eqz v8, :cond_a

    .line 331
    invoke-virtual {v5, v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzy(Ljava/lang/Integer;)V

    .line 334
    :cond_a
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzK()Ljava/lang/Object;

    .line 337
    move-result-object v6

    .line 338
    monitor-enter v6

    .line 339
    :try_start_1
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 342
    move-result-object v4

    .line 343
    iget-object v7, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 345
    new-instance v9, Ljava/util/ArrayList;

    .line 347
    iget-object v10, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zzd:Ljava/util/Collection;

    .line 349
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 352
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 355
    invoke-static {v9}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    .line 358
    move-result-object v14

    .line 359
    new-instance v11, Lcom/google/android/libraries/places/internal/zzbyl;

    .line 361
    iget-object v12, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zzb:Ljava/util/List;

    .line 363
    iget-object v13, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zzc:Ljava/util/Collection;

    .line 365
    iget-object v15, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 367
    iget-boolean v7, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zzg:Z

    .line 369
    iget-boolean v9, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zza:Z

    .line 371
    iget-boolean v10, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zzh:Z

    .line 373
    iget v4, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zze:I

    .line 375
    move/from16 v19, v4

    .line 377
    move/from16 v16, v7

    .line 379
    move/from16 v17, v9

    .line 381
    move/from16 v18, v10

    .line 383
    invoke-direct/range {v11 .. v19}, Lcom/google/android/libraries/places/internal/zzbyl;-><init>(Ljava/util/List;Ljava/util/Collection;Ljava/util/Collection;Lcom/google/android/libraries/places/internal/zzbyu;ZZZI)V

    .line 386
    invoke-virtual {v5, v11}, Lcom/google/android/libraries/places/internal/zzbyw;->zzR(Lcom/google/android/libraries/places/internal/zzbyl;)V

    .line 389
    if-eqz v8, :cond_c

    .line 391
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 394
    move-result-object v4

    .line 395
    invoke-virtual {v5, v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzz(Lcom/google/android/libraries/places/internal/zzbyl;)Z

    .line 398
    move-result v4

    .line 399
    if-nez v4, :cond_b

    .line 401
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 404
    move-result-object v4

    .line 405
    iget-object v4, v4, Lcom/google/android/libraries/places/internal/zzbyl;->zzd:Ljava/util/Collection;

    .line 407
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 410
    move-result v4

    .line 411
    if-nez v4, :cond_c

    .line 413
    goto :goto_4

    .line 414
    :catchall_1
    move-exception v0

    .line 415
    goto :goto_5

    .line 416
    :cond_b
    :goto_4
    monitor-exit v6

    .line 417
    return-void

    .line 418
    :cond_c
    monitor-exit v6

    .line 419
    goto/16 :goto_c

    .line 421
    :goto_5
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 422
    throw v0

    .line 423
    :cond_d
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzH()Lcom/google/android/libraries/places/internal/zzbyx;

    .line 426
    move-result-object v6

    .line 427
    const-wide/16 v9, 0x0

    .line 429
    if-nez v6, :cond_f

    .line 431
    :cond_e
    move v6, v7

    .line 432
    goto/16 :goto_9

    .line 434
    :cond_f
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzH()Lcom/google/android/libraries/places/internal/zzbyx;

    .line 437
    move-result-object v6

    .line 438
    iget-object v6, v6, Lcom/google/android/libraries/places/internal/zzbyx;->zzf:Ljava/util/Set;

    .line 440
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzg()Lcom/google/android/libraries/places/internal/zzbnd;

    .line 443
    move-result-object v11

    .line 444
    invoke-interface {v6, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 447
    move-result v6

    .line 448
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzbyt;->zze(Lcom/google/android/libraries/places/internal/zzbma;)Ljava/lang/Integer;

    .line 451
    move-result-object v11

    .line 452
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzO()Lcom/google/android/libraries/places/internal/zzbyv;

    .line 455
    move-result-object v12

    .line 456
    if-eqz v12, :cond_10

    .line 458
    if-nez v6, :cond_11

    .line 460
    if-eqz v11, :cond_10

    .line 462
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 465
    move-result v12

    .line 466
    if-gez v12, :cond_10

    .line 468
    goto :goto_6

    .line 469
    :cond_10
    move v12, v7

    .line 470
    goto :goto_7

    .line 471
    :cond_11
    :goto_6
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzO()Lcom/google/android/libraries/places/internal/zzbyv;

    .line 474
    move-result-object v12

    .line 475
    invoke-virtual {v12}, Lcom/google/android/libraries/places/internal/zzbyv;->zzb()Z

    .line 478
    move-result v12

    .line 479
    xor-int/2addr v12, v8

    .line 480
    :goto_7
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzH()Lcom/google/android/libraries/places/internal/zzbyx;

    .line 483
    move-result-object v13

    .line 484
    iget v13, v13, Lcom/google/android/libraries/places/internal/zzbyx;->zza:I

    .line 486
    iget v14, v5, Lcom/google/android/libraries/places/internal/zzbyu;->zzd:I

    .line 488
    add-int/2addr v14, v8

    .line 489
    if-le v13, v14, :cond_e

    .line 491
    if-nez v12, :cond_e

    .line 493
    if-nez v11, :cond_12

    .line 495
    if-eqz v6, :cond_e

    .line 497
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzH()Lcom/google/android/libraries/places/internal/zzbyx;

    .line 500
    move-result-object v6

    .line 501
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzab()J

    .line 504
    move-result-wide v9

    .line 505
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzab()J

    .line 508
    move-result-wide v11

    .line 509
    invoke-static {v9, v10}, Lcom/google/android/libraries/places/internal/zzbyw;->zzj(J)J

    .line 512
    move-result-wide v9

    .line 513
    long-to-double v11, v11

    .line 514
    iget-wide v13, v6, Lcom/google/android/libraries/places/internal/zzbyx;->zzd:D

    .line 516
    mul-double/2addr v11, v13

    .line 517
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzH()Lcom/google/android/libraries/places/internal/zzbyx;

    .line 520
    move-result-object v6

    .line 521
    double-to-long v11, v11

    .line 522
    iget-wide v13, v6, Lcom/google/android/libraries/places/internal/zzbyx;->zzc:J

    .line 524
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->min(JJ)J

    .line 527
    move-result-wide v11

    .line 528
    invoke-virtual {v4, v11, v12}, Lcom/google/android/libraries/places/internal/zzbyw;->zzac(J)V

    .line 531
    :goto_8
    move v6, v8

    .line 532
    goto :goto_9

    .line 533
    :cond_12
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 536
    move-result v6

    .line 537
    if-ltz v6, :cond_e

    .line 539
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 541
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 544
    move-result v9

    .line 545
    int-to-long v9, v9

    .line 546
    invoke-virtual {v6, v9, v10}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 549
    move-result-wide v9

    .line 550
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzH()Lcom/google/android/libraries/places/internal/zzbyx;

    .line 553
    move-result-object v6

    .line 554
    iget-wide v11, v6, Lcom/google/android/libraries/places/internal/zzbyx;->zzb:J

    .line 556
    invoke-virtual {v4, v11, v12}, Lcom/google/android/libraries/places/internal/zzbyw;->zzac(J)V

    .line 559
    goto :goto_8

    .line 560
    :goto_9
    if-eqz v6, :cond_15

    .line 562
    iget v0, v5, Lcom/google/android/libraries/places/internal/zzbyu;->zzd:I

    .line 564
    add-int/2addr v0, v8

    .line 565
    invoke-virtual {v4, v0, v7}, Lcom/google/android/libraries/places/internal/zzbyw;->zzq(IZ)Lcom/google/android/libraries/places/internal/zzbyu;

    .line 568
    move-result-object v0

    .line 569
    if-eqz v0, :cond_16

    .line 571
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzK()Ljava/lang/Object;

    .line 574
    move-result-object v2

    .line 575
    monitor-enter v2

    .line 576
    :try_start_2
    new-instance v3, Lcom/google/android/libraries/places/internal/zzbyg;

    .line 578
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzK()Ljava/lang/Object;

    .line 581
    move-result-object v5

    .line 582
    invoke-direct {v3, v5}, Lcom/google/android/libraries/places/internal/zzbyg;-><init>(Ljava/lang/Object;)V

    .line 585
    invoke-virtual {v4, v3}, Lcom/google/android/libraries/places/internal/zzbyw;->zzZ(Lcom/google/android/libraries/places/internal/zzbyg;)V

    .line 588
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 589
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 591
    new-instance v4, Lcom/google/android/libraries/places/internal/zzbyo;

    .line 593
    invoke-direct {v4, v1, v3, v0}, Lcom/google/android/libraries/places/internal/zzbyo;-><init>(Lcom/google/android/libraries/places/internal/zzbyt;Lcom/google/android/libraries/places/internal/zzbyg;Lcom/google/android/libraries/places/internal/zzbyu;)V

    .line 596
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbyw;->zzG()Ljava/util/concurrent/ScheduledExecutorService;

    .line 599
    move-result-object v0

    .line 600
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 602
    invoke-interface {v0, v4, v9, v10, v2}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 605
    move-result-object v0

    .line 606
    invoke-virtual {v3, v0}, Lcom/google/android/libraries/places/internal/zzbyg;->zza(Ljava/util/concurrent/Future;)V

    .line 609
    return-void

    .line 610
    :catchall_2
    move-exception v0

    .line 611
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 612
    throw v0

    .line 613
    :cond_13
    :goto_a
    iget-object v0, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 615
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 617
    iget v3, v2, Lcom/google/android/libraries/places/internal/zzbyu;->zzd:I

    .line 619
    invoke-virtual {v0, v3, v8}, Lcom/google/android/libraries/places/internal/zzbyw;->zzq(IZ)Lcom/google/android/libraries/places/internal/zzbyu;

    .line 622
    move-result-object v3

    .line 623
    if-eqz v3, :cond_16

    .line 625
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzJ()Z

    .line 628
    move-result v4

    .line 629
    if-eqz v4, :cond_14

    .line 631
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzK()Ljava/lang/Object;

    .line 634
    move-result-object v4

    .line 635
    monitor-enter v4

    .line 636
    :try_start_4
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 639
    move-result-object v5

    .line 640
    new-instance v6, Ljava/util/ArrayList;

    .line 642
    iget-object v7, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zzd:Ljava/util/Collection;

    .line 644
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 647
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 650
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 653
    invoke-static {v6}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    .line 656
    move-result-object v11

    .line 657
    new-instance v8, Lcom/google/android/libraries/places/internal/zzbyl;

    .line 659
    iget-object v9, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zzb:Ljava/util/List;

    .line 661
    iget-object v10, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zzc:Ljava/util/Collection;

    .line 663
    iget-object v12, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 665
    iget-boolean v13, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zzg:Z

    .line 667
    iget-boolean v14, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zza:Z

    .line 669
    iget-boolean v15, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zzh:Z

    .line 671
    iget v2, v5, Lcom/google/android/libraries/places/internal/zzbyl;->zze:I

    .line 673
    move/from16 v16, v2

    .line 675
    invoke-direct/range {v8 .. v16}, Lcom/google/android/libraries/places/internal/zzbyl;-><init>(Ljava/util/List;Ljava/util/Collection;Ljava/util/Collection;Lcom/google/android/libraries/places/internal/zzbyu;ZZZI)V

    .line 678
    invoke-virtual {v0, v8}, Lcom/google/android/libraries/places/internal/zzbyw;->zzR(Lcom/google/android/libraries/places/internal/zzbyl;)V

    .line 681
    monitor-exit v4

    .line 682
    goto :goto_b

    .line 683
    :catchall_3
    move-exception v0

    .line 684
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 685
    throw v0

    .line 686
    :cond_14
    :goto_b
    iget-object v0, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 688
    new-instance v2, Lcom/google/android/libraries/places/internal/zzbyq;

    .line 690
    invoke-direct {v2, v1, v3}, Lcom/google/android/libraries/places/internal/zzbyq;-><init>(Lcom/google/android/libraries/places/internal/zzbyt;Lcom/google/android/libraries/places/internal/zzbyu;)V

    .line 693
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzE()Ljava/util/concurrent/Executor;

    .line 696
    move-result-object v0

    .line 697
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 700
    return-void

    .line 701
    :cond_15
    :goto_c
    iget-object v4, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 703
    iget-object v5, v1, Lcom/google/android/libraries/places/internal/zzbyt;->zza:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 705
    invoke-virtual {v4, v5}, Lcom/google/android/libraries/places/internal/zzbyw;->zzp(Lcom/google/android/libraries/places/internal/zzbyu;)V

    .line 708
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzbyw;->zzQ()Lcom/google/android/libraries/places/internal/zzbyl;

    .line 711
    move-result-object v6

    .line 712
    iget-object v6, v6, Lcom/google/android/libraries/places/internal/zzbyl;->zzf:Lcom/google/android/libraries/places/internal/zzbyu;

    .line 714
    if-ne v6, v5, :cond_16

    .line 716
    invoke-virtual {v4, v0, v2, v3}, Lcom/google/android/libraries/places/internal/zzbyw;->zzB(Lcom/google/android/libraries/places/internal/zzbng;Lcom/google/android/libraries/places/internal/zzbpd;Lcom/google/android/libraries/places/internal/zzbma;)V

    .line 719
    :cond_16
    return-void

    .line 720
    :goto_d
    :try_start_5
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 721
    throw v0
.end method

.method public final zzd()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbyt;->zzb:Lcom/google/android/libraries/places/internal/zzbyw;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzm()Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbyw;->zzF()Ljava/util/concurrent/Executor;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/google/android/libraries/places/internal/zzbys;

    .line 16
    invoke-direct {v1, p0}, Lcom/google/android/libraries/places/internal/zzbys;-><init>(Lcom/google/android/libraries/places/internal/zzbyt;)V

    .line 19
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbno;

    .line 21
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbno;->zzb(Ljava/lang/Runnable;)V

    .line 24
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbno;->zza()V

    .line 27
    return-void
.end method
