.class public final Lcom/google/android/libraries/places/internal/zzdh;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzD:Lcom/google/android/libraries/places/internal/zzdh;

.field private static volatile zzE:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzA:I

.field private zzB:F

.field private zzC:F

.field private zzb:I

.field private zze:I

.field private zzf:I

.field private zzg:I

.field private zzh:I

.field private zzi:I

.field private zzj:F

.field private zzk:I

.field private zzl:I

.field private zzm:F

.field private zzn:I

.field private zzo:I

.field private zzp:I

.field private zzq:I

.field private zzr:F

.field private zzs:F

.field private zzt:F

.field private zzu:I

.field private zzv:F

.field private zzw:I

.field private zzx:I

.field private zzy:I

.field private zzz:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzdh;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzdh;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzdh;->zzD:Lcom/google/android/libraries/places/internal/zzdh;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzdh;

    .line 10
    invoke-static {v1, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbx(Ljava/lang/Class;Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbdm;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzdh;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzdh;->zzD:Lcom/google/android/libraries/places/internal/zzdh;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzdh;->zzE:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzdh;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzdh;->zzE:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzdh;->zzD:Lcom/google/android/libraries/places/internal/zzdh;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzdh;->zzE:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzdh;->zzD:Lcom/google/android/libraries/places/internal/zzdh;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzde;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzde;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzdh;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzdh;-><init>()V

    .line 64
    return-object v0

    .line 65
    :cond_6
    const-string v2, "zzb"

    .line 67
    const-string v3, "zze"

    .line 69
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzcy;->zza()Lcom/google/android/libraries/places/internal/zzbds;

    .line 72
    move-result-object v4

    .line 73
    const-string v5, "zzf"

    .line 75
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzda;->zza()Lcom/google/android/libraries/places/internal/zzbds;

    .line 78
    move-result-object v6

    .line 79
    const-string v7, "zzg"

    .line 81
    sget-object v8, Lcom/google/android/libraries/places/internal/zzdg;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 83
    const-string v9, "zzh"

    .line 85
    sget-object v10, Lcom/google/android/libraries/places/internal/zzdf;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 87
    const-string v11, "zzi"

    .line 89
    const-string v12, "zzj"

    .line 91
    const-string v13, "zzk"

    .line 93
    const-string v14, "zzl"

    .line 95
    const-string v15, "zzm"

    .line 97
    const-string v16, "zzn"

    .line 99
    const-string v17, "zzo"

    .line 101
    const-string v18, "zzp"

    .line 103
    const-string v19, "zzq"

    .line 105
    const-string v20, "zzr"

    .line 107
    const-string v21, "zzs"

    .line 109
    const-string v22, "zzt"

    .line 111
    const-string v23, "zzu"

    .line 113
    const-string v24, "zzv"

    .line 115
    const-string v25, "zzw"

    .line 117
    const-string v26, "zzx"

    .line 119
    const-string v27, "zzy"

    .line 121
    const-string v28, "zzz"

    .line 123
    const-string v29, "zzA"

    .line 125
    const-string v30, "zzB"

    .line 127
    const-string v31, "zzC"

    .line 129
    filled-new-array/range {v2 .. v31}, [Ljava/lang/Object;

    .line 132
    move-result-object v0

    .line 133
    sget-object v1, Lcom/google/android/libraries/places/internal/zzdh;->zzD:Lcom/google/android/libraries/places/internal/zzdh;

    .line 135
    const-string v2, "\u0001\u0019\u0000\u0001\u0001\u0019\u0019\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u180c\u0001\u0003\u180c\u0002\u0004\u180c\u0003\u0005\u1004\u0004\u0006\u1001\u0005\u0007\u1004\u0006\u0008\u1004\u0007\t\u1001\u0008\n\u1004\t\u000b\u1004\n\u000c\u1004\u000b\r\u1004\u000c\u000e\u1001\r\u000f\u1001\u000e\u0010\u1001\u000f\u0011\u1004\u0010\u0012\u1001\u0011\u0013\u1004\u0012\u0014\u1004\u0013\u0015\u1004\u0014\u0016\u1001\u0015\u0017\u1004\u0016\u0018\u1001\u0017\u0019\u1001\u0018"

    .line 137
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    move-result-object v0

    .line 141
    return-object v0

    .line 142
    :cond_7
    const/4 v0, 0x1

    .line 143
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 146
    move-result-object v0

    .line 147
    return-object v0
.end method
