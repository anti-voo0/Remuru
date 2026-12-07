.class public final Lcom/google/android/libraries/places/internal/zzajx;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzx:Lcom/google/android/libraries/places/internal/zzajx;

.field private static volatile zzy:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:I

.field private zzg:I

.field private zzh:I

.field private zzi:Z

.field private zzj:Lcom/google/android/libraries/places/internal/zzbdu;

.field private zzk:I

.field private zzl:Lcom/google/android/libraries/places/internal/zzajd;

.field private zzm:Lcom/google/android/libraries/places/internal/zzajt;

.field private zzn:Lcom/google/android/libraries/places/internal/zzaie;

.field private zzo:Lcom/google/android/libraries/places/internal/zzajn;

.field private zzp:Lcom/google/android/libraries/places/internal/zzajj;

.field private zzq:Lcom/google/android/libraries/places/internal/zzajp;

.field private zzr:Lcom/google/android/libraries/places/internal/zzaih;

.field private zzs:Lcom/google/android/libraries/places/internal/zzaim;

.field private zzt:Lcom/google/android/libraries/places/internal/zzake;

.field private zzu:Lcom/google/android/libraries/places/internal/zzakl;

.field private zzv:Lcom/google/android/libraries/places/internal/zzaiv;

.field private zzw:Lcom/google/android/libraries/places/internal/zzair;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzajx;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzajx;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzajx;->zzx:Lcom/google/android/libraries/places/internal/zzajx;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzajx;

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
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbB()Lcom/google/android/libraries/places/internal/zzbdu;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzajx;->zzj:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 10
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzajx;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzajx;->zzx:Lcom/google/android/libraries/places/internal/zzajx;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzajx;->zzy:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzajx;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzajx;->zzy:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzajx;->zzx:Lcom/google/android/libraries/places/internal/zzajx;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzajx;->zzy:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzajx;->zzx:Lcom/google/android/libraries/places/internal/zzajx;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaju;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzaju;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzajx;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzajx;-><init>()V

    .line 64
    return-object v0

    .line 65
    :cond_6
    const-string v2, "zzb"

    .line 67
    const-string v3, "zzf"

    .line 69
    sget-object v4, Lcom/google/android/libraries/places/internal/zzajv;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 71
    const-string v5, "zzg"

    .line 73
    sget-object v6, Lcom/google/android/libraries/places/internal/zzajw;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 75
    const-string v7, "zzh"

    .line 77
    const-string v8, "zzl"

    .line 79
    const-string v9, "zzm"

    .line 81
    const-string v10, "zzn"

    .line 83
    const-string v11, "zzo"

    .line 85
    const-string v12, "zzi"

    .line 87
    const-string v13, "zzp"

    .line 89
    const-string v14, "zzq"

    .line 91
    const-string v15, "zzj"

    .line 93
    const-string v16, "zzk"

    .line 95
    const-string v17, "zzr"

    .line 97
    const-string v18, "zzs"

    .line 99
    const-string v19, "zzt"

    .line 101
    const-string v20, "zzu"

    .line 103
    const-string v21, "zze"

    .line 105
    const-string v22, "zzv"

    .line 107
    const-string v23, "zzw"

    .line 109
    filled-new-array/range {v2 .. v23}, [Ljava/lang/Object;

    .line 112
    move-result-object v0

    .line 113
    sget-object v1, Lcom/google/android/libraries/places/internal/zzajx;->zzx:Lcom/google/android/libraries/places/internal/zzajx;

    .line 115
    const-string v2, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0001\u0000\u0001\u180c\u0001\u0002\u180c\u0002\u0003\u1004\u0003\u0004\u1009\u0006\u0005\u1009\u0007\u0006\u1009\u0008\u0007\u1009\t\u0008\u1007\u0004\t\u1009\n\n\u1009\u000b\u000b\u0016\u000c\u1004\u0005\r\u1009\u000c\u000e\u1009\r\u000f\u1009\u000e\u0010\u1009\u000f\u0011\u1004\u0000\u0012\u1009\u0010\u0013\u1009\u0011"

    .line 117
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    move-result-object v0

    .line 121
    return-object v0

    .line 122
    :cond_7
    const/4 v0, 0x1

    .line 123
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 126
    move-result-object v0

    .line 127
    return-object v0
.end method
