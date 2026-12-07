.class public final Lcom/google/android/libraries/places/internal/zzapc;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzm:Lcom/google/android/libraries/places/internal/zzapc;

.field private static volatile zzn:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:Lcom/google/android/libraries/places/internal/zzaln;

.field private zzf:I

.field private zzg:I

.field private zzh:Z

.field private zzi:J

.field private zzj:I

.field private zzk:I

.field private zzl:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzapc;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzapc;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzapc;->zzm:Lcom/google/android/libraries/places/internal/zzapc;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzapc;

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

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzapc;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzapc;->zzm:Lcom/google/android/libraries/places/internal/zzapc;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 3
    if-eqz p1, :cond_7

    .line 5
    const/4 v0, 0x2

    .line 6
    if-eq p1, v0, :cond_6

    .line 8
    const/4 v0, 0x3

    .line 9
    if-eq p1, v0, :cond_5

    .line 11
    const/4 v0, 0x4

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eq p1, v0, :cond_4

    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p1, v0, :cond_3

    .line 18
    const/4 v0, 0x6

    .line 19
    if-ne p1, v0, :cond_2

    .line 21
    sget-object p1, Lcom/google/android/libraries/places/internal/zzapc;->zzn:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez p1, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzapc;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object p1, Lcom/google/android/libraries/places/internal/zzapc;->zzn:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez p1, :cond_0

    .line 32
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v0, Lcom/google/android/libraries/places/internal/zzapc;->zzm:Lcom/google/android/libraries/places/internal/zzapc;

    .line 36
    invoke-direct {p1, v0}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object p1, Lcom/google/android/libraries/places/internal/zzapc;->zzn:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    move-object p1, v0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    :goto_0
    monitor-exit v1

    .line 46
    return-object p1

    .line 47
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p1

    .line 49
    :cond_1
    return-object p1

    .line 50
    :cond_2
    throw v1

    .line 51
    :cond_3
    sget-object p1, Lcom/google/android/libraries/places/internal/zzapc;->zzm:Lcom/google/android/libraries/places/internal/zzapc;

    .line 53
    return-object p1

    .line 54
    :cond_4
    new-instance p1, Lcom/google/android/libraries/places/internal/zzaoz;

    .line 56
    invoke-direct {p1, v1}, Lcom/google/android/libraries/places/internal/zzaoz;-><init>([B)V

    .line 59
    return-object p1

    .line 60
    :cond_5
    new-instance p1, Lcom/google/android/libraries/places/internal/zzapc;

    .line 62
    invoke-direct {p1}, Lcom/google/android/libraries/places/internal/zzapc;-><init>()V

    .line 65
    return-object p1

    .line 66
    :cond_6
    const-string v0, "zzb"

    .line 68
    const-string v1, "zze"

    .line 70
    const-string v2, "zzf"

    .line 72
    sget-object v3, Lcom/google/android/libraries/places/internal/zzalo;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 74
    const-string v4, "zzg"

    .line 76
    sget-object v5, Lcom/google/android/libraries/places/internal/zzapb;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 78
    const-string v6, "zzh"

    .line 80
    const-string v7, "zzi"

    .line 82
    const-string v8, "zzj"

    .line 84
    sget-object v9, Lcom/google/android/libraries/places/internal/zzapa;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 86
    const-string v10, "zzk"

    .line 88
    const-string v11, "zzl"

    .line 90
    sget-object v12, Lcom/google/android/libraries/places/internal/zzako;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 92
    filled-new-array/range {v0 .. v12}, [Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    sget-object v0, Lcom/google/android/libraries/places/internal/zzapc;->zzm:Lcom/google/android/libraries/places/internal/zzapc;

    .line 98
    const-string v1, "\u0001\u0008\u0000\u0001\u0001\u0008\u0008\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u180c\u0001\u0003\u180c\u0002\u0004\u1007\u0003\u0005\u1002\u0004\u0006\u180c\u0005\u0007\u1004\u0006\u0008\u180c\u0007"

    .line 100
    invoke-static {v0, v1, p1}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object p1

    .line 104
    return-object p1

    .line 105
    :cond_7
    const/4 p1, 0x1

    .line 106
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method
