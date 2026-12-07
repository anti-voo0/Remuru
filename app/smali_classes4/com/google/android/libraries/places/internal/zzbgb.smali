.class final Lcom/google/android/libraries/places/internal/zzbgb;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field static final zza:J

.field static final zzb:Z

.field private static final zzc:Lsun/misc/Unsafe;

.field private static final zzd:Ljava/lang/Class;

.field private static final zze:Z

.field private static final zzf:Lcom/google/android/libraries/places/internal/zzbga;

.field private static final zzg:Z

.field private static final zzh:Z


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    .line 1
    const-class v0, Ljava/lang/Class;

    .line 3
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbgb;->zzq()Lsun/misc/Unsafe;

    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Lcom/google/android/libraries/places/internal/zzbgb;->zzc:Lsun/misc/Unsafe;

    .line 9
    sget v2, Lcom/google/android/libraries/places/internal/zzbby;->zza:I

    .line 11
    const-class v2, Llibcore/io/Memory;

    .line 13
    sput-object v2, Lcom/google/android/libraries/places/internal/zzbgb;->zzd:Ljava/lang/Class;

    .line 15
    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 17
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzbgb;->zzr(Ljava/lang/Class;)Z

    .line 20
    move-result v3

    .line 21
    sput-boolean v3, Lcom/google/android/libraries/places/internal/zzbgb;->zze:Z

    .line 23
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 25
    invoke-static {v4}, Lcom/google/android/libraries/places/internal/zzbgb;->zzr(Ljava/lang/Class;)Z

    .line 28
    move-result v5

    .line 29
    const/4 v6, 0x0

    .line 30
    if-nez v1, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    if-eqz v3, :cond_1

    .line 35
    new-instance v6, Lcom/google/android/libraries/places/internal/zzbfz;

    .line 37
    invoke-direct {v6, v1}, Lcom/google/android/libraries/places/internal/zzbfz;-><init>(Lsun/misc/Unsafe;)V

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    if-eqz v5, :cond_2

    .line 43
    new-instance v6, Lcom/google/android/libraries/places/internal/zzbfy;

    .line 45
    invoke-direct {v6, v1}, Lcom/google/android/libraries/places/internal/zzbfy;-><init>(Lsun/misc/Unsafe;)V

    .line 48
    :cond_2
    :goto_0
    sput-object v6, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 50
    const-string v1, "getLong"

    .line 52
    const-class v3, Ljava/lang/reflect/Field;

    .line 54
    const-string v5, "objectFieldOffset"

    .line 56
    const/4 v7, 0x1

    .line 57
    const/4 v8, 0x0

    .line 58
    const-class v9, Ljava/lang/Object;

    .line 60
    if-nez v6, :cond_3

    .line 62
    :goto_1
    move v6, v8

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    iget-object v6, v6, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 66
    :try_start_0
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    move-result-object v6

    .line 70
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 73
    move-result-object v10

    .line 74
    invoke-virtual {v6, v5, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 77
    filled-new-array {v9, v2}, [Ljava/lang/Class;

    .line 80
    move-result-object v10

    .line 81
    invoke-virtual {v6, v1, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 84
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbgb;->zzB()Ljava/lang/reflect/Field;

    .line 87
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    if-nez v6, :cond_4

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    move v6, v7

    .line 92
    goto :goto_2

    .line 93
    :catchall_0
    move-exception v6

    .line 94
    invoke-static {v6}, Lcom/google/android/libraries/places/internal/zzbgb;->zzy(Ljava/lang/Throwable;)V

    .line 97
    goto :goto_1

    .line 98
    :goto_2
    sput-boolean v6, Lcom/google/android/libraries/places/internal/zzbgb;->zzg:Z

    .line 100
    sget-object v6, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 102
    if-nez v6, :cond_5

    .line 104
    :goto_3
    move v0, v8

    .line 105
    goto :goto_4

    .line 106
    :cond_5
    iget-object v6, v6, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 108
    :try_start_1
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    move-result-object v6

    .line 112
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v6, v5, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 119
    const-string v3, "arrayBaseOffset"

    .line 121
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v6, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 128
    const-string v3, "arrayIndexScale"

    .line 130
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v6, v3, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 137
    const-string v0, "getInt"

    .line 139
    filled-new-array {v9, v2}, [Ljava/lang/Class;

    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {v6, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 146
    const-string v0, "putInt"

    .line 148
    filled-new-array {v9, v2, v4}, [Ljava/lang/Class;

    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v6, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 155
    filled-new-array {v9, v2}, [Ljava/lang/Class;

    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {v6, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 162
    const-string v0, "putLong"

    .line 164
    filled-new-array {v9, v2, v2}, [Ljava/lang/Class;

    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v6, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 171
    const-string v0, "getObject"

    .line 173
    filled-new-array {v9, v2}, [Ljava/lang/Class;

    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v6, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 180
    const-string v0, "putObject"

    .line 182
    filled-new-array {v9, v2, v9}, [Ljava/lang/Class;

    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v6, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 189
    move v0, v7

    .line 190
    goto :goto_4

    .line 191
    :catchall_1
    move-exception v0

    .line 192
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzy(Ljava/lang/Throwable;)V

    .line 195
    goto :goto_3

    .line 196
    :goto_4
    sput-boolean v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzh:Z

    .line 198
    const-class v0, [B

    .line 200
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzz(Ljava/lang/Class;)I

    .line 203
    move-result v0

    .line 204
    int-to-long v0, v0

    .line 205
    sput-wide v0, Lcom/google/android/libraries/places/internal/zzbgb;->zza:J

    .line 207
    const-class v0, [Z

    .line 209
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzz(Ljava/lang/Class;)I

    .line 212
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzA(Ljava/lang/Class;)I

    .line 215
    const-class v0, [I

    .line 217
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzz(Ljava/lang/Class;)I

    .line 220
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzA(Ljava/lang/Class;)I

    .line 223
    const-class v0, [J

    .line 225
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzz(Ljava/lang/Class;)I

    .line 228
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzA(Ljava/lang/Class;)I

    .line 231
    const-class v0, [F

    .line 233
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzz(Ljava/lang/Class;)I

    .line 236
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzA(Ljava/lang/Class;)I

    .line 239
    const-class v0, [D

    .line 241
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzz(Ljava/lang/Class;)I

    .line 244
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzA(Ljava/lang/Class;)I

    .line 247
    const-class v0, [Ljava/lang/Object;

    .line 249
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzz(Ljava/lang/Class;)I

    .line 252
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzA(Ljava/lang/Class;)I

    .line 255
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbgb;->zzB()Ljava/lang/reflect/Field;

    .line 258
    move-result-object v0

    .line 259
    if-eqz v0, :cond_6

    .line 261
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 263
    if-eqz v1, :cond_6

    .line 265
    iget-object v1, v1, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 267
    invoke-virtual {v1, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 270
    :cond_6
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 273
    move-result-object v0

    .line 274
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 276
    if-ne v0, v1, :cond_7

    .line 278
    goto :goto_5

    .line 279
    :cond_7
    move v7, v8

    .line 280
    :goto_5
    sput-boolean v7, Lcom/google/android/libraries/places/internal/zzbgb;->zzb:Z

    .line 282
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static zzA(Ljava/lang/Class;)I
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzh:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 7
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 9
    invoke-virtual {v0, p0}, Lsun/misc/Unsafe;->arrayIndexScale(Ljava/lang/Class;)I

    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, -0x1

    .line 15
    return p0
.end method

.method private static zzB()Ljava/lang/reflect/Field;
    .locals 3

    .prologue
    .line 1
    sget v0, Lcom/google/android/libraries/places/internal/zzbby;->zza:I

    .line 3
    const-string v0, "effectiveDirectAddress"

    .line 5
    const-class v1, Ljava/nio/Buffer;

    .line 7
    invoke-static {v1, v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzC(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    const-string v0, "address"

    .line 15
    invoke-static {v1, v0}, Lcom/google/android/libraries/places/internal/zzbgb;->zzC(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-virtual {v0}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 24
    move-result-object v1

    .line 25
    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 27
    if-ne v1, v2, :cond_0

    .line 29
    return-object v0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :cond_1
    return-object v0
.end method

.method private static zzC(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 0

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 4
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method private static zzD(Ljava/lang/Object;JB)V
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    const-wide/16 v1, -0x4

    .line 7
    and-long/2addr v1, p1

    .line 8
    invoke-virtual {v0, p0, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 11
    move-result v3

    .line 12
    long-to-int p1, p1

    .line 13
    not-int p1, p1

    .line 14
    and-int/lit8 p1, p1, 0x3

    .line 16
    shl-int/lit8 p1, p1, 0x3

    .line 18
    const/16 p2, 0xff

    .line 20
    shl-int v4, p2, p1

    .line 22
    not-int v4, v4

    .line 23
    and-int/2addr v3, v4

    .line 24
    and-int/2addr p2, p3

    .line 25
    shl-int p1, p2, p1

    .line 27
    or-int/2addr p1, v3

    .line 28
    invoke-virtual {v0, p0, v1, v2, p1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 31
    return-void
.end method

.method private static zzE(Ljava/lang/Object;JB)V
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    const-wide/16 v1, -0x4

    .line 7
    and-long/2addr v1, p1

    .line 8
    invoke-virtual {v0, p0, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 11
    move-result v3

    .line 12
    long-to-int p1, p1

    .line 13
    and-int/lit8 p1, p1, 0x3

    .line 15
    shl-int/lit8 p1, p1, 0x3

    .line 17
    const/16 p2, 0xff

    .line 19
    shl-int v4, p2, p1

    .line 21
    not-int v4, v4

    .line 22
    and-int/2addr v3, v4

    .line 23
    and-int/2addr p2, p3

    .line 24
    shl-int p1, p2, p1

    .line 26
    or-int/2addr p1, v3

    .line 27
    invoke-virtual {v0, p0, v1, v2, p1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 30
    return-void
.end method

.method static zza()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzh:Z

    .line 3
    return v0
.end method

.method static zzb()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzg:Z

    .line 3
    return v0
.end method

.method static zzc(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzc:Lsun/misc/Unsafe;

    .line 3
    invoke-virtual {v0, p0}, Lsun/misc/Unsafe;->allocateInstance(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p0

    .line 8
    :catch_0
    move-exception p0

    .line 9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    throw v0
.end method

.method static zzd(Ljava/lang/Object;J)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    invoke-virtual {v0, p0, p1, p2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method static zze(Ljava/lang/Object;JI)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    invoke-virtual {v0, p0, p1, p2, p3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 8
    return-void
.end method

.method static zzf(Ljava/lang/Object;J)J
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    invoke-virtual {v0, p0, p1, p2}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method static zzg(Ljava/lang/Object;JJ)V
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    move-object v2, p0

    .line 6
    move-wide v3, p1

    .line 7
    move-wide v5, p3

    .line 8
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 11
    return-void
.end method

.method static zzh(Ljava/lang/Object;J)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbga;->zzb(Ljava/lang/Object;J)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method static zzi(Ljava/lang/Object;JZ)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbga;->zzc(Ljava/lang/Object;JZ)V

    .line 6
    return-void
.end method

.method static zzj(Ljava/lang/Object;J)F
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbga;->zzd(Ljava/lang/Object;J)F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method static zzk(Ljava/lang/Object;JF)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbga;->zze(Ljava/lang/Object;JF)V

    .line 6
    return-void
.end method

.method static zzl(Ljava/lang/Object;J)D
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/android/libraries/places/internal/zzbga;->zzf(Ljava/lang/Object;J)D

    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method static zzm(Ljava/lang/Object;JD)V
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move-wide v4, p3

    .line 6
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/libraries/places/internal/zzbga;->zzg(Ljava/lang/Object;JD)V

    .line 9
    return-void
.end method

.method static zzn(Ljava/lang/Object;J)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    invoke-virtual {v0, p0, p1, p2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static zzo(Ljava/lang/Object;JLjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    invoke-virtual {v0, p0, p1, p2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 8
    return-void
.end method

.method static zzp([BJB)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    sget-wide v1, Lcom/google/android/libraries/places/internal/zzbgb;->zza:J

    .line 5
    add-long/2addr v1, p1

    .line 6
    invoke-virtual {v0, p0, v1, v2, p3}, Lcom/google/android/libraries/places/internal/zzbga;->zza(Ljava/lang/Object;JB)V

    .line 9
    return-void
.end method

.method static zzq()Lsun/misc/Unsafe;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbfx;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbfx;-><init>()V

    .line 6
    invoke-static {v0}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lsun/misc/Unsafe;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-object v0

    .line 13
    :catchall_0
    const/4 v0, 0x0

    .line 14
    return-object v0
.end method

.method static zzr(Ljava/lang/Class;)Z
    .locals 6

    .prologue
    .line 1
    const-class v0, [B

    .line 3
    sget v1, Lcom/google/android/libraries/places/internal/zzbby;->zza:I

    .line 5
    :try_start_0
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbgb;->zzd:Ljava/lang/Class;

    .line 7
    const-string v2, "peekLong"

    .line 9
    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 11
    filled-new-array {p0, v3}, [Ljava/lang/Class;

    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    const-string v2, "pokeLong"

    .line 20
    sget-object v4, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 22
    filled-new-array {p0, v4, v3}, [Ljava/lang/Class;

    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 29
    const-string v2, "pokeInt"

    .line 31
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 33
    filled-new-array {p0, v4, v3}, [Ljava/lang/Class;

    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v1, v2, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 40
    const-string v2, "peekInt"

    .line 42
    filled-new-array {p0, v3}, [Ljava/lang/Class;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 49
    const-string v2, "pokeByte"

    .line 51
    sget-object v3, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 53
    filled-new-array {p0, v3}, [Ljava/lang/Class;

    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 60
    const-string v2, "peekByte"

    .line 62
    filled-new-array {p0}, [Ljava/lang/Class;

    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 69
    const-string v2, "pokeByteArray"

    .line 71
    filled-new-array {p0, v0, v4, v4}, [Ljava/lang/Class;

    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 78
    const-string v2, "peekByteArray"

    .line 80
    filled-new-array {p0, v0, v4, v4}, [Ljava/lang/Class;

    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    const/4 p0, 0x1

    .line 88
    return p0

    .line 89
    :catchall_0
    const/4 p0, 0x0

    .line 90
    return p0
.end method

.method static synthetic zzs(Ljava/lang/Object;JB)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbgb;->zzD(Ljava/lang/Object;JB)V

    .line 4
    return-void
.end method

.method static synthetic zzt(Ljava/lang/Object;JB)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbgb;->zzE(Ljava/lang/Object;JB)V

    .line 4
    return-void
.end method

.method static synthetic zzu(Ljava/lang/Object;J)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    const-wide/16 v1, -0x4

    .line 7
    and-long/2addr v1, p1

    .line 8
    invoke-virtual {v0, p0, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 11
    move-result p0

    .line 12
    not-long p1, p1

    .line 13
    const-wide/16 v0, 0x3

    .line 15
    and-long/2addr p1, v0

    .line 16
    const/4 v0, 0x3

    .line 17
    shl-long/2addr p1, v0

    .line 18
    long-to-int p1, p1

    .line 19
    ushr-int/2addr p0, p1

    .line 20
    and-int/lit16 p0, p0, 0xff

    .line 22
    int-to-byte p0, p0

    .line 23
    if-eqz p0, :cond_0

    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method static synthetic zzv(Ljava/lang/Object;J)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 3
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 5
    const-wide/16 v1, -0x4

    .line 7
    and-long/2addr v1, p1

    .line 8
    invoke-virtual {v0, p0, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 11
    move-result p0

    .line 12
    const-wide/16 v0, 0x3

    .line 14
    and-long/2addr p1, v0

    .line 15
    const/4 v0, 0x3

    .line 16
    shl-long/2addr p1, v0

    .line 17
    long-to-int p1, p1

    .line 18
    ushr-int/2addr p0, p1

    .line 19
    and-int/lit16 p0, p0, 0xff

    .line 21
    int-to-byte p0, p0

    .line 22
    if-eqz p0, :cond_0

    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method static synthetic zzw(Ljava/lang/Object;JZ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbgb;->zzD(Ljava/lang/Object;JB)V

    .line 4
    return-void
.end method

.method static synthetic zzx(Ljava/lang/Object;JZ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/libraries/places/internal/zzbgb;->zzE(Ljava/lang/Object;JB)V

    .line 4
    return-void
.end method

.method static synthetic zzy(Ljava/lang/Throwable;)V
    .locals 4

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/internal/zzbgb;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 13
    const-string v2, "platform method missing - proto runtime falling back to safer methods: "

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    const-string v2, "com.google.protobuf.UnsafeUtil"

    .line 25
    const-string v3, "logMissingMethod"

    .line 27
    invoke-virtual {v0, v1, v2, v3, p0}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    return-void
.end method

.method private static zzz(Ljava/lang/Class;)I
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzh:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbgb;->zzf:Lcom/google/android/libraries/places/internal/zzbga;

    .line 7
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzbga;->zza:Lsun/misc/Unsafe;

    .line 9
    invoke-virtual {v0, p0}, Lsun/misc/Unsafe;->arrayBaseOffset(Ljava/lang/Class;)I

    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, -0x1

    .line 15
    return p0
.end method
