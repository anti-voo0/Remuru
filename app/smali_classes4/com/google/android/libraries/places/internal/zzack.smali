.class public final Lcom/google/android/libraries/places/internal/zzack;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzv:Lcom/google/android/libraries/places/internal/zzack;

.field private static volatile zzw:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:Ljava/lang/Object;

.field private zzg:Lcom/google/android/libraries/places/internal/zzacd;

.field private zzh:Lcom/google/android/libraries/places/internal/zzaca;

.field private zzi:Lcom/google/android/libraries/places/internal/zzach;

.field private zzj:I

.field private zzk:I

.field private zzl:J

.field private zzm:I

.field private zzn:I

.field private zzo:J

.field private zzp:I

.field private zzq:J

.field private zzr:J

.field private zzs:Lcom/google/android/libraries/places/internal/zzbdv;

.field private zzt:Lcom/google/android/libraries/places/internal/zzbdv;

.field private zzu:Lcom/google/android/libraries/places/internal/zzbdw;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzack;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzack;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzack;->zzv:Lcom/google/android/libraries/places/internal/zzack;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzack;

    .line 10
    invoke-static {v1, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbx(Ljava/lang/Class;Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbdm;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzack;->zze:I

    .line 7
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbD()Lcom/google/android/libraries/places/internal/zzbdv;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzack;->zzs:Lcom/google/android/libraries/places/internal/zzbdv;

    .line 13
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbD()Lcom/google/android/libraries/places/internal/zzbdv;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzack;->zzt:Lcom/google/android/libraries/places/internal/zzbdv;

    .line 19
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbE()Lcom/google/android/libraries/places/internal/zzbdw;

    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzack;->zzu:Lcom/google/android/libraries/places/internal/zzbdw;

    .line 25
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzack;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzack;->zzv:Lcom/google/android/libraries/places/internal/zzack;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .prologue
    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 3
    if-eqz v0, :cond_7

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_6

    .line 8
    const/4 v1, 0x3

    .line 9
    if-eq v0, v1, :cond_5

    .line 11
    const/4 v1, 0x4

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eq v0, v1, :cond_4

    .line 15
    const/4 v1, 0x5

    .line 16
    if-eq v0, v1, :cond_3

    .line 18
    const/4 v1, 0x6

    .line 19
    if-ne v0, v1, :cond_2

    .line 21
    sget-object v0, Lcom/google/android/libraries/places/internal/zzack;->zzw:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzack;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzack;->zzw:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzack;->zzv:Lcom/google/android/libraries/places/internal/zzack;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzack;->zzw:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    monitor-exit v1

    .line 45
    return-object v0

    .line 46
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw v0

    .line 48
    :cond_1
    return-object v0

    .line 49
    :cond_2
    throw v2

    .line 50
    :cond_3
    sget-object v0, Lcom/google/android/libraries/places/internal/zzack;->zzv:Lcom/google/android/libraries/places/internal/zzack;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaby;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzaby;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzack;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzack;-><init>()V

    .line 64
    return-object v0

    .line 65
    :cond_6
    const-string v2, "zzf"

    .line 67
    const-string v3, "zze"

    .line 69
    const-string v4, "zzb"

    .line 71
    const-string v5, "zzg"

    .line 73
    const-string v6, "zzh"

    .line 75
    const-string v7, "zzj"

    .line 77
    sget-object v8, Lcom/google/android/libraries/places/internal/zzaco;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 79
    const-string v9, "zzk"

    .line 81
    sget-object v10, Lcom/google/android/libraries/places/internal/zzacn;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 83
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzb;->zza()Lcom/google/android/libraries/places/internal/zzbds;

    .line 86
    move-result-object v11

    .line 87
    const-string v12, "zzl"

    .line 89
    const-string v13, "zzm"

    .line 91
    const-string v15, "zzn"

    .line 93
    const-string v17, "zzo"

    .line 95
    const-string v18, "zzp"

    .line 97
    const-string v19, "zzq"

    .line 99
    const-string v20, "zzr"

    .line 101
    const-string v21, "zzs"

    .line 103
    const-string v22, "zzt"

    .line 105
    const-string v23, "zzu"

    .line 107
    const-class v24, Lcom/google/android/libraries/places/internal/zzacj;

    .line 109
    const-string v25, "zzi"

    .line 111
    move-object v14, v8

    .line 112
    move-object/from16 v16, v10

    .line 114
    filled-new-array/range {v2 .. v25}, [Ljava/lang/Object;

    .line 117
    move-result-object v0

    .line 118
    sget-object v1, Lcom/google/android/libraries/places/internal/zzack;->zzv:Lcom/google/android/libraries/places/internal/zzack;

    .line 120
    const-string v2, "\u0001\u0012\u0001\u0001\u0001\u0012\u0012\u0000\u0003\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u00035\u0000\u0004\u180c\u0003\u0005\u180c\u0004\u0006\u083f\u0000\u00077\u0000\u0008\u1002\u0005\t\u180c\u0006\n\u180c\u0007\u000b\u1002\u0008\u000c\u1004\t\r\u1002\n\u000e\u1002\u000b\u000f%\u0010%\u0011\u001b\u0012\u1009\u0002"

    .line 122
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    move-result-object v0

    .line 126
    return-object v0

    .line 127
    :cond_7
    const/4 v0, 0x1

    .line 128
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 131
    move-result-object v0

    .line 132
    return-object v0
.end method
