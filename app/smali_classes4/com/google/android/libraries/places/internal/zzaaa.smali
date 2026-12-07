.class public final Lcom/google/android/libraries/places/internal/zzaaa;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzt:Lcom/google/android/libraries/places/internal/zzaaa;

.field private static volatile zzu:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:Lcom/google/android/libraries/places/internal/zzaam;

.field private zzg:Lcom/google/android/libraries/places/internal/zzaao;

.field private zzh:Lcom/google/android/libraries/places/internal/zzaup;

.field private zzi:Lcom/google/android/libraries/places/internal/zzabj;

.field private zzj:Lcom/google/android/libraries/places/internal/zzabu;

.field private zzk:Lcom/google/android/libraries/places/internal/zzabl;

.field private zzl:Lcom/google/android/libraries/places/internal/zzaaq;

.field private zzm:Lcom/google/android/libraries/places/internal/zzaak;

.field private zzn:Lcom/google/android/libraries/places/internal/zzabd;

.field private zzo:Lcom/google/android/libraries/places/internal/zzabf;

.field private zzp:Lcom/google/android/libraries/places/internal/zzaaw;

.field private zzq:Lcom/google/android/libraries/places/internal/zzaae;

.field private zzr:Lcom/google/android/libraries/places/internal/zzabp;

.field private zzs:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaaa;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzaaa;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaaa;->zzt:Lcom/google/android/libraries/places/internal/zzaaa;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzaaa;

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
    const/4 v0, 0x2

    .line 5
    iput-byte v0, p0, Lcom/google/android/libraries/places/internal/zzaaa;->zzs:B

    .line 7
    const/4 v0, 0x1

    .line 8
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaaa;->zze:I

    .line 10
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzaaa;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaaa;->zzt:Lcom/google/android/libraries/places/internal/zzaaa;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    add-int/lit8 v0, p1, -0x1

    .line 5
    if-eqz v0, :cond_8

    .line 7
    const/4 v2, 0x2

    .line 8
    if-eq v0, v2, :cond_7

    .line 10
    const/4 v2, 0x3

    .line 11
    if-eq v0, v2, :cond_6

    .line 13
    const/4 v2, 0x4

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eq v0, v2, :cond_5

    .line 17
    const/4 v2, 0x5

    .line 18
    if-eq v0, v2, :cond_4

    .line 20
    const/4 v2, 0x6

    .line 21
    if-eq v0, v2, :cond_1

    .line 23
    if-nez p2, :cond_0

    .line 25
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x1

    .line 28
    :goto_0
    iput-byte v0, v1, Lcom/google/android/libraries/places/internal/zzaaa;->zzs:B

    .line 30
    return-object v3

    .line 31
    :cond_1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaaa;->zzu:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 33
    if-nez v0, :cond_3

    .line 35
    const-class v2, Lcom/google/android/libraries/places/internal/zzaaa;

    .line 37
    monitor-enter v2

    .line 38
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaaa;->zzu:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 40
    if-nez v0, :cond_2

    .line 42
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 44
    sget-object v3, Lcom/google/android/libraries/places/internal/zzaaa;->zzt:Lcom/google/android/libraries/places/internal/zzaaa;

    .line 46
    invoke-direct {v0, v3}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 49
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaaa;->zzu:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    :goto_1
    monitor-exit v2

    .line 55
    return-object v0

    .line 56
    :goto_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw v0

    .line 58
    :cond_3
    return-object v0

    .line 59
    :cond_4
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaaa;->zzt:Lcom/google/android/libraries/places/internal/zzaaa;

    .line 61
    return-object v0

    .line 62
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzzy;

    .line 64
    invoke-direct {v0, v3}, Lcom/google/android/libraries/places/internal/zzzy;-><init>([B)V

    .line 67
    return-object v0

    .line 68
    :cond_6
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaaa;

    .line 70
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzaaa;-><init>()V

    .line 73
    return-object v0

    .line 74
    :cond_7
    const-string v2, "zzb"

    .line 76
    const-string v3, "zze"

    .line 78
    sget-object v4, Lcom/google/android/libraries/places/internal/zzzz;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 80
    const-string v5, "zzf"

    .line 82
    const-string v6, "zzg"

    .line 84
    const-string v7, "zzh"

    .line 86
    const-string v8, "zzi"

    .line 88
    const-string v9, "zzj"

    .line 90
    const-string v10, "zzk"

    .line 92
    const-string v11, "zzl"

    .line 94
    const-string v12, "zzm"

    .line 96
    const-string v13, "zzn"

    .line 98
    const-string v14, "zzo"

    .line 100
    const-string v15, "zzp"

    .line 102
    const-string v16, "zzq"

    .line 104
    const-string v17, "zzr"

    .line 106
    filled-new-array/range {v2 .. v17}, [Ljava/lang/Object;

    .line 109
    move-result-object v0

    .line 110
    sget-object v2, Lcom/google/android/libraries/places/internal/zzaaa;->zzt:Lcom/google/android/libraries/places/internal/zzaaa;

    .line 112
    const-string v3, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0001\u0001\u180c\u0000\u0002\u1009\u0001\u0003\u1009\u0002\u0004\u1409\u0003\u0005\u1009\u0004\u0006\u1009\u0005\u0007\u1009\u0006\u0008\u1009\u0007\t\u1009\u0008\n\u1009\t\u000b\u1009\n\u000c\u1009\u000b\r\u1009\u000c\u000e\u1009\r"

    .line 114
    invoke-static {v2, v3, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    move-result-object v0

    .line 118
    return-object v0

    .line 119
    :cond_8
    iget-byte v0, v1, Lcom/google/android/libraries/places/internal/zzaaa;->zzs:B

    .line 121
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 124
    move-result-object v0

    .line 125
    return-object v0
.end method
