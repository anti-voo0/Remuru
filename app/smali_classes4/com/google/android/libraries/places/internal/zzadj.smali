.class public final Lcom/google/android/libraries/places/internal/zzadj;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzB:Lcom/google/android/libraries/places/internal/zzadj;

.field private static volatile zzC:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzA:I

.field private zzb:I

.field private zze:I

.field private zzf:I

.field private zzg:I

.field private zzh:I

.field private zzi:I

.field private zzj:I

.field private zzk:I

.field private zzl:I

.field private zzm:I

.field private zzn:I

.field private zzo:I

.field private zzp:I

.field private zzq:I

.field private zzr:I

.field private zzs:I

.field private zzt:Lcom/google/android/libraries/places/internal/zzadq;

.field private zzu:Lcom/google/android/libraries/places/internal/zzads;

.field private zzv:Lcom/google/android/libraries/places/internal/zzadg;

.field private zzw:Lcom/google/android/libraries/places/internal/zzadl;

.field private zzx:Lcom/google/android/libraries/places/internal/zzadn;

.field private zzy:I

.field private zzz:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzadj;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzadj;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzadj;->zzB:Lcom/google/android/libraries/places/internal/zzadj;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzadj;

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

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzadj;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzadj;->zzB:Lcom/google/android/libraries/places/internal/zzadj;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzadj;->zzC:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzadj;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzadj;->zzC:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzadj;->zzB:Lcom/google/android/libraries/places/internal/zzadj;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzadj;->zzC:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzadj;->zzB:Lcom/google/android/libraries/places/internal/zzadj;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzadh;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzadh;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzadj;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzadj;-><init>()V

    .line 64
    return-object v0

    .line 65
    :cond_6
    const-string v2, "zzb"

    .line 67
    const-string v3, "zzf"

    .line 69
    const-string v4, "zzg"

    .line 71
    const-string v5, "zzh"

    .line 73
    const-string v6, "zzi"

    .line 75
    const-string v7, "zzj"

    .line 77
    const-string v8, "zzk"

    .line 79
    const-string v9, "zzl"

    .line 81
    const-string v10, "zzm"

    .line 83
    const-string v11, "zzn"

    .line 85
    const-string v12, "zzo"

    .line 87
    const-string v13, "zzp"

    .line 89
    const-string v14, "zzq"

    .line 91
    const-string v15, "zzr"

    .line 93
    const-string v16, "zzs"

    .line 95
    const-string v17, "zzt"

    .line 97
    const-string v18, "zze"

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
    sget-object v24, Lcom/google/android/libraries/places/internal/zzadi;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 111
    const-string v25, "zzz"

    .line 113
    const-string v26, "zzA"

    .line 115
    filled-new-array/range {v2 .. v26}, [Ljava/lang/Object;

    .line 118
    move-result-object v0

    .line 119
    sget-object v1, Lcom/google/android/libraries/places/internal/zzadj;->zzB:Lcom/google/android/libraries/places/internal/zzadj;

    .line 121
    const-string v2, "\u0001\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001\u100b\u0001\u0002\u100b\u0002\u0003\u100b\u0003\u0004\u100b\u0004\u0005\u100b\u0005\u0006\u100b\u0006\u0007\u100b\u0007\u0008\u100b\u0008\t\u100b\t\n\u100b\n\u000b\u100b\u000b\u000c\u100b\u000c\r\u100b\r\u000e\u100b\u000e\u000f\u1009\u000f\u0010\u100b\u0000\u0011\u1009\u0010\u0012\u1009\u0011\u0013\u1009\u0012\u0014\u1009\u0013\u0015\u180c\u0014\u0016\u100b\u0015\u0017\u100b\u0016"

    .line 123
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    move-result-object v0

    .line 127
    return-object v0

    .line 128
    :cond_7
    const/4 v0, 0x1

    .line 129
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 132
    move-result-object v0

    .line 133
    return-object v0
.end method
