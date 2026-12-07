.class public final Lcom/google/android/libraries/places/internal/zzv;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzx:Lcom/google/android/libraries/places/internal/zzv;

.field private static volatile zzy:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:Lcom/google/android/libraries/places/internal/zzcn;

.field private zzf:I

.field private zzg:J

.field private zzh:I

.field private zzi:I

.field private zzj:J

.field private zzk:J

.field private zzl:J

.field private zzm:F

.field private zzn:J

.field private zzo:I

.field private zzp:Z

.field private zzq:I

.field private zzr:Lcom/google/android/libraries/places/internal/zzbdw;

.field private zzs:Lcom/google/android/libraries/places/internal/zzbdw;

.field private zzt:I

.field private zzu:I

.field private zzv:I

.field private zzw:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzv;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzv;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzv;->zzx:Lcom/google/android/libraries/places/internal/zzv;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzv;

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
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbE()Lcom/google/android/libraries/places/internal/zzbdw;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzv;->zzr:Lcom/google/android/libraries/places/internal/zzbdw;

    .line 10
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbE()Lcom/google/android/libraries/places/internal/zzbdw;

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzv;->zzs:Lcom/google/android/libraries/places/internal/zzbdw;

    .line 16
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzv;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzv;->zzx:Lcom/google/android/libraries/places/internal/zzv;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzv;->zzy:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzv;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzv;->zzy:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzv;->zzx:Lcom/google/android/libraries/places/internal/zzv;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzv;->zzy:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzv;->zzx:Lcom/google/android/libraries/places/internal/zzv;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzt;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzt;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzv;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzv;-><init>()V

    .line 64
    return-object v0

    .line 65
    :cond_6
    const-string v2, "zzb"

    .line 67
    const-string v3, "zze"

    .line 69
    const-string v4, "zzf"

    .line 71
    sget-object v5, Lcom/google/android/libraries/places/internal/zzu;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 73
    const-string v6, "zzg"

    .line 75
    const-string v7, "zzh"

    .line 77
    sget-object v8, Lcom/google/android/libraries/places/internal/zzat;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 79
    const-string v9, "zzi"

    .line 81
    sget-object v10, Lcom/google/android/libraries/places/internal/zzn;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 83
    const-string v11, "zzj"

    .line 85
    const-string v12, "zzk"

    .line 87
    const-string v13, "zzl"

    .line 89
    const-string v14, "zzm"

    .line 91
    const-string v15, "zzn"

    .line 93
    const-string v16, "zzo"

    .line 95
    const-string v17, "zzp"

    .line 97
    const-string v18, "zzq"

    .line 99
    sget-object v19, Lcom/google/android/libraries/places/internal/zzac;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 101
    const-string v20, "zzr"

    .line 103
    const-class v21, Lcom/google/android/libraries/places/internal/zzas;

    .line 105
    const-string v22, "zzs"

    .line 107
    const-class v23, Lcom/google/android/libraries/places/internal/zzas;

    .line 109
    const-string v24, "zzt"

    .line 111
    const-string v25, "zzu"

    .line 113
    const-string v26, "zzw"

    .line 115
    const-string v27, "zzv"

    .line 117
    filled-new-array/range {v2 .. v27}, [Ljava/lang/Object;

    .line 120
    move-result-object v0

    .line 121
    sget-object v1, Lcom/google/android/libraries/places/internal/zzv;->zzx:Lcom/google/android/libraries/places/internal/zzv;

    .line 123
    const-string v2, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0002\u0000\u0001\u1009\u0000\u0002\u180c\u0001\u0003\u1002\u0002\u0004\u180c\u0003\u0005\u180c\u0004\u0006\u1002\u0005\u0007\u1002\u0006\u0008\u1002\u0007\t\u1001\u0008\n\u1002\t\u000b\u1004\n\u000c\u1007\u000b\r\u180c\u000c\u000e\u001b\u000f\u001b\u0010\u1004\r\u0011\u1004\u000e\u0012\u1002\u0010\u0013\u1004\u000f"

    .line 125
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    move-result-object v0

    .line 129
    return-object v0

    .line 130
    :cond_7
    const/4 v0, 0x1

    .line 131
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 134
    move-result-object v0

    .line 135
    return-object v0
.end method
