.class public final Lcom/google/android/libraries/places/internal/zzea;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzD:Lcom/google/android/libraries/places/internal/zzea;

.field private static volatile zzE:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzA:Z

.field private zzB:I

.field private zzC:I

.field private zzb:I

.field private zze:I

.field private zzf:I

.field private zzg:F

.field private zzh:I

.field private zzi:I

.field private zzj:F

.field private zzk:I

.field private zzl:I

.field private zzm:I

.field private zzn:F

.field private zzo:I

.field private zzp:I

.field private zzq:I

.field private zzr:F

.field private zzs:F

.field private zzt:F

.field private zzu:F

.field private zzv:F

.field private zzw:Z

.field private zzx:I

.field private zzy:I

.field private zzz:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzea;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzea;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzea;->zzD:Lcom/google/android/libraries/places/internal/zzea;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzea;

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

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzea;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzea;->zzD:Lcom/google/android/libraries/places/internal/zzea;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzea;->zzE:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzea;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzea;->zzE:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzea;->zzD:Lcom/google/android/libraries/places/internal/zzea;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzea;->zzE:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzea;->zzD:Lcom/google/android/libraries/places/internal/zzea;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzdx;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzdx;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzea;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzea;-><init>()V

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
    const-string v5, "zzg"

    .line 73
    const-string v6, "zzh"

    .line 75
    const-string v7, "zzi"

    .line 77
    const-string v8, "zzj"

    .line 79
    const-string v9, "zzk"

    .line 81
    const-string v10, "zzl"

    .line 83
    const-string v11, "zzm"

    .line 85
    const-string v12, "zzn"

    .line 87
    const-string v13, "zzo"

    .line 89
    const-string v14, "zzp"

    .line 91
    const-string v15, "zzq"

    .line 93
    const-string v16, "zzr"

    .line 95
    const-string v17, "zzs"

    .line 97
    const-string v18, "zzt"

    .line 99
    const-string v19, "zzu"

    .line 101
    const-string v20, "zzv"

    .line 103
    const-string v21, "zzw"

    .line 105
    const-string v22, "zzx"

    .line 107
    const-string v23, "zzy"

    .line 109
    const-string v24, "zzz"

    .line 111
    sget-object v25, Lcom/google/android/libraries/places/internal/zzdy;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 113
    const-string v26, "zzA"

    .line 115
    const-string v27, "zzB"

    .line 117
    const-string v28, "zzC"

    .line 119
    sget-object v29, Lcom/google/android/libraries/places/internal/zzdz;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 121
    filled-new-array/range {v2 .. v29}, [Ljava/lang/Object;

    .line 124
    move-result-object v0

    .line 125
    sget-object v1, Lcom/google/android/libraries/places/internal/zzea;->zzD:Lcom/google/android/libraries/places/internal/zzea;

    .line 127
    const-string v2, "\u0001\u0019\u0000\u0001\u0001\u0019\u0019\u0000\u0000\u0000\u0001\u1004\u0000\u0002\u1004\u0001\u0003\u1001\u0002\u0004\u1004\u0003\u0005\u1004\u0004\u0006\u1001\u0005\u0007\u1004\u0006\u0008\u1004\u0007\t\u1004\u0008\n\u1001\t\u000b\u1004\n\u000c\u1004\u000b\r\u1004\u000c\u000e\u1001\r\u000f\u1001\u000e\u0010\u1001\u000f\u0011\u1001\u0010\u0012\u1001\u0011\u0013\u1007\u0012\u0014\u1004\u0013\u0015\u1004\u0014\u0016\u180c\u0015\u0017\u1007\u0016\u0018\u1004\u0017\u0019\u180c\u0018"

    .line 129
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    move-result-object v0

    .line 133
    return-object v0

    .line 134
    :cond_7
    const/4 v0, 0x1

    .line 135
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 138
    move-result-object v0

    .line 139
    return-object v0
.end method
