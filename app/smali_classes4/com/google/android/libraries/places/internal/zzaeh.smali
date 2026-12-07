.class public final Lcom/google/android/libraries/places/internal/zzaeh;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzs:Lcom/google/android/libraries/places/internal/zzaeh;

.field private static volatile zzt:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:J

.field private zzf:I

.field private zzg:I

.field private zzh:I

.field private zzi:I

.field private zzj:I

.field private zzk:Lcom/google/android/libraries/places/internal/zzbdv;

.field private zzl:J

.field private zzm:I

.field private zzn:I

.field private zzo:I

.field private zzp:J

.field private zzq:I

.field private zzr:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaeh;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzaeh;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaeh;->zzs:Lcom/google/android/libraries/places/internal/zzaeh;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzaeh;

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
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbD()Lcom/google/android/libraries/places/internal/zzbdv;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzaeh;->zzk:Lcom/google/android/libraries/places/internal/zzbdv;

    .line 10
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzaeh;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaeh;->zzs:Lcom/google/android/libraries/places/internal/zzaeh;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaeh;->zzt:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzaeh;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaeh;->zzt:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzaeh;->zzs:Lcom/google/android/libraries/places/internal/zzaeh;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaeh;->zzt:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaeh;->zzs:Lcom/google/android/libraries/places/internal/zzaeh;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaeg;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzaeg;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaeh;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzaeh;-><init>()V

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
    sget-object v6, Lcom/google/android/libraries/places/internal/zzaee;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 75
    const-string v7, "zzh"

    .line 77
    sget-object v8, Lcom/google/android/libraries/places/internal/zzaed;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 79
    const-string v9, "zzi"

    .line 81
    sget-object v10, Lcom/google/android/libraries/places/internal/zzaeb;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 83
    const-string v11, "zzj"

    .line 85
    const-string v12, "zzk"

    .line 87
    const-string v13, "zzl"

    .line 89
    const-string v14, "zzm"

    .line 91
    const-string v16, "zzn"

    .line 93
    const-string v18, "zzo"

    .line 95
    const-string v20, "zzp"

    .line 97
    const-string v21, "zzq"

    .line 99
    const-string v22, "zzr"

    .line 101
    move-object v15, v6

    .line 102
    move-object/from16 v17, v8

    .line 104
    move-object/from16 v19, v10

    .line 106
    filled-new-array/range {v2 .. v22}, [Ljava/lang/Object;

    .line 109
    move-result-object v0

    .line 110
    sget-object v1, Lcom/google/android/libraries/places/internal/zzaeh;->zzs:Lcom/google/android/libraries/places/internal/zzaeh;

    .line 112
    const-string v2, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0001\u0000\u0001\u1002\u0000\u0002\u1004\u0001\u0003\u180c\u0002\u0004\u180c\u0003\u0005\u180c\u0004\u0006\u1004\u0005\u0007\u0014\u0008\u1002\u0006\t\u180c\u0007\n\u180c\u0008\u000b\u180c\t\u000c\u1002\n\r\u1004\u000b\u000e\u1002\u000c"

    .line 114
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    move-result-object v0

    .line 118
    return-object v0

    .line 119
    :cond_7
    const/4 v0, 0x1

    .line 120
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 123
    move-result-object v0

    .line 124
    return-object v0
.end method
