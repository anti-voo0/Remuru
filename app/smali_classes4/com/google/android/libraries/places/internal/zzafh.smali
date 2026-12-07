.class public final Lcom/google/android/libraries/places/internal/zzafh;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzv:Lcom/google/android/libraries/places/internal/zzafh;

.field private static volatile zzw:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:Lcom/google/android/libraries/places/internal/zzafe;

.field private zzf:Lcom/google/android/libraries/places/internal/zzbdw;

.field private zzg:Lcom/google/android/libraries/places/internal/zzaeq;

.field private zzh:Lcom/google/android/libraries/places/internal/zzaeq;

.field private zzi:Lcom/google/android/libraries/places/internal/zzzp;

.field private zzj:I

.field private zzk:Lcom/google/android/libraries/places/internal/zzaes;

.field private zzl:Lcom/google/android/libraries/places/internal/zzaeo;

.field private zzm:Lcom/google/android/libraries/places/internal/zzael;

.field private zzn:Lcom/google/android/libraries/places/internal/zzaeu;

.field private zzo:Lcom/google/android/libraries/places/internal/zzbdw;

.field private zzp:Lcom/google/android/libraries/places/internal/zzaej;

.field private zzq:Lcom/google/android/libraries/places/internal/zzaew;

.field private zzr:Lcom/google/android/libraries/places/internal/zzady;

.field private zzs:Lcom/google/android/libraries/places/internal/zzafy;

.field private zzt:Lcom/google/android/libraries/places/internal/zzaga;

.field private zzu:Lcom/google/android/libraries/places/internal/zzafp;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzafh;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzafh;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzafh;->zzv:Lcom/google/android/libraries/places/internal/zzafh;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzafh;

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
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzafh;->zzf:Lcom/google/android/libraries/places/internal/zzbdw;

    .line 10
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbE()Lcom/google/android/libraries/places/internal/zzbdw;

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzafh;->zzo:Lcom/google/android/libraries/places/internal/zzbdw;

    .line 16
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzafh;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzafh;->zzv:Lcom/google/android/libraries/places/internal/zzafh;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzafh;->zzw:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzafh;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzafh;->zzw:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzafh;->zzv:Lcom/google/android/libraries/places/internal/zzafh;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzafh;->zzw:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzafh;->zzv:Lcom/google/android/libraries/places/internal/zzafh;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaff;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzaff;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzafh;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzafh;-><init>()V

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
    const-class v5, Lcom/google/android/libraries/places/internal/zzafj;

    .line 73
    const-string v6, "zzg"

    .line 75
    const-string v7, "zzh"

    .line 77
    const-string v8, "zzi"

    .line 79
    const-string v9, "zzj"

    .line 81
    sget-object v10, Lcom/google/android/libraries/places/internal/zzafg;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 83
    const-string v11, "zzk"

    .line 85
    const-string v12, "zzl"

    .line 87
    const-string v13, "zzm"

    .line 89
    const-string v14, "zzn"

    .line 91
    const-string v15, "zzo"

    .line 93
    const-class v16, Lcom/google/android/libraries/places/internal/zzafa;

    .line 95
    const-string v17, "zzp"

    .line 97
    const-string v18, "zzq"

    .line 99
    const-string v19, "zzr"

    .line 101
    const-string v20, "zzs"

    .line 103
    const-string v21, "zzt"

    .line 105
    const-string v22, "zzu"

    .line 107
    filled-new-array/range {v2 .. v22}, [Ljava/lang/Object;

    .line 110
    move-result-object v0

    .line 111
    sget-object v1, Lcom/google/android/libraries/places/internal/zzafh;->zzv:Lcom/google/android/libraries/places/internal/zzafh;

    .line 113
    const-string v2, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0002\u0000\u0001\u1009\u0000\u0002\u001b\u0003\u1009\u0001\u0004\u1009\u0002\u0005\u1009\u0003\u0006\u180c\u0004\u0007\u1009\u0005\u0008\u1009\u0006\t\u1009\u0007\n\u1009\u0008\u000b\u001b\u000c\u1009\t\r\u1009\n\u000e\u1009\u000b\u000f\u1009\u000c\u0010\u1009\r\u0011\u1009\u000e"

    .line 115
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    move-result-object v0

    .line 119
    return-object v0

    .line 120
    :cond_7
    const/4 v0, 0x1

    .line 121
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 124
    move-result-object v0

    .line 125
    return-object v0
.end method
