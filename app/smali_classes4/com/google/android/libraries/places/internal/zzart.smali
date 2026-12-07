.class public final Lcom/google/android/libraries/places/internal/zzart;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzs:Lcom/google/android/libraries/places/internal/zzart;

.field private static volatile zzt:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:I

.field private zzg:J

.field private zzh:J

.field private zzi:I

.field private zzj:I

.field private zzk:I

.field private zzl:I

.field private zzm:I

.field private zzn:Lcom/google/android/libraries/places/internal/zzbch;

.field private zzo:Lcom/google/android/libraries/places/internal/zzbch;

.field private zzp:F

.field private zzq:I

.field private zzr:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzart;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzart;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzart;->zzs:Lcom/google/android/libraries/places/internal/zzart;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzart;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbch;->zzb:Lcom/google/android/libraries/places/internal/zzbch;

    .line 6
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzart;->zzn:Lcom/google/android/libraries/places/internal/zzbch;

    .line 8
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzart;->zzo:Lcom/google/android/libraries/places/internal/zzbch;

    .line 10
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzart;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzart;->zzs:Lcom/google/android/libraries/places/internal/zzart;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzart;->zzt:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzart;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzart;->zzt:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzart;->zzs:Lcom/google/android/libraries/places/internal/zzart;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzart;->zzt:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzart;->zzs:Lcom/google/android/libraries/places/internal/zzart;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzars;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzars;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzart;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzart;-><init>()V

    .line 64
    return-object v0

    .line 65
    :cond_6
    const-string v1, "zzb"

    .line 67
    const-string v2, "zze"

    .line 69
    const-string v3, "zzf"

    .line 71
    const-string v4, "zzl"

    .line 73
    const-string v5, "zzm"

    .line 75
    const-string v6, "zzg"

    .line 77
    const-string v7, "zzn"

    .line 79
    const-string v8, "zzh"

    .line 81
    const-string v9, "zzo"

    .line 83
    const-string v10, "zzi"

    .line 85
    const-string v11, "zzj"

    .line 87
    const-string v12, "zzp"

    .line 89
    const-string v13, "zzq"

    .line 91
    const-string v14, "zzk"

    .line 93
    const-string v15, "zzr"

    .line 95
    filled-new-array/range {v1 .. v15}, [Ljava/lang/Object;

    .line 98
    move-result-object v0

    .line 99
    sget-object v1, Lcom/google/android/libraries/places/internal/zzart;->zzs:Lcom/google/android/libraries/places/internal/zzart;

    .line 101
    const-string v2, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001\u1004\u0000\u0002\u1004\u0001\u0003\u1004\u0007\u0004\u1004\u0008\u0005\u1002\u0002\u0006\u100a\t\u0007\u1002\u0003\u0008\u100a\n\t\u1004\u0004\n\u1004\u0005\u000b\u1001\u000b\u000c\u1004\u000c\r\u1004\u0006\u000e\u1004\r"

    .line 103
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    :cond_7
    const/4 v0, 0x1

    .line 109
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 112
    move-result-object v0

    .line 113
    return-object v0
.end method
