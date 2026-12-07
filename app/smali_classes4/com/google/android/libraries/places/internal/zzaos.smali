.class public final Lcom/google/android/libraries/places/internal/zzaos;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzi:Lcom/google/android/libraries/places/internal/zzaos;

.field private static volatile zzj:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:Lcom/google/android/libraries/places/internal/zzamk;

.field private zzf:I

.field private zzg:I

.field private zzh:Lcom/google/android/libraries/places/internal/zzapl;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaos;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzaos;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaos;->zzi:Lcom/google/android/libraries/places/internal/zzaos;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzaos;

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

.method public static zza()Lcom/google/android/libraries/places/internal/zzaoq;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaos;->zzi:Lcom/google/android/libraries/places/internal/zzaos;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbt()Lcom/google/android/libraries/places/internal/zzbdg;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/libraries/places/internal/zzaoq;

    .line 9
    return-object v0
.end method

.method static synthetic zze()Lcom/google/android/libraries/places/internal/zzaos;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaos;->zzi:Lcom/google/android/libraries/places/internal/zzaos;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 3
    if-eqz p1, :cond_7

    .line 5
    const/4 p2, 0x2

    .line 6
    if-eq p1, p2, :cond_6

    .line 8
    const/4 p2, 0x3

    .line 9
    if-eq p1, p2, :cond_5

    .line 11
    const/4 p2, 0x4

    .line 12
    const/4 p3, 0x0

    .line 13
    if-eq p1, p2, :cond_4

    .line 15
    const/4 p2, 0x5

    .line 16
    if-eq p1, p2, :cond_3

    .line 18
    const/4 p2, 0x6

    .line 19
    if-ne p1, p2, :cond_2

    .line 21
    sget-object p1, Lcom/google/android/libraries/places/internal/zzaos;->zzj:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez p1, :cond_1

    .line 25
    const-class p2, Lcom/google/android/libraries/places/internal/zzaos;

    .line 27
    monitor-enter p2

    .line 28
    :try_start_0
    sget-object p1, Lcom/google/android/libraries/places/internal/zzaos;->zzj:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez p1, :cond_0

    .line 32
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object p3, Lcom/google/android/libraries/places/internal/zzaos;->zzi:Lcom/google/android/libraries/places/internal/zzaos;

    .line 36
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object p1, Lcom/google/android/libraries/places/internal/zzaos;->zzj:Lcom/google/android/libraries/places/internal/zzbfb;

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
    monitor-exit p2

    .line 46
    return-object p1

    .line 47
    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p1

    .line 49
    :cond_1
    return-object p1

    .line 50
    :cond_2
    throw p3

    .line 51
    :cond_3
    sget-object p1, Lcom/google/android/libraries/places/internal/zzaos;->zzi:Lcom/google/android/libraries/places/internal/zzaos;

    .line 53
    return-object p1

    .line 54
    :cond_4
    new-instance p1, Lcom/google/android/libraries/places/internal/zzaoq;

    .line 56
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzaoq;-><init>([B)V

    .line 59
    return-object p1

    .line 60
    :cond_5
    new-instance p1, Lcom/google/android/libraries/places/internal/zzaos;

    .line 62
    invoke-direct {p1}, Lcom/google/android/libraries/places/internal/zzaos;-><init>()V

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
    sget-object v3, Lcom/google/android/libraries/places/internal/zzaor;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 74
    const-string v4, "zzg"

    .line 76
    const-string v5, "zzh"

    .line 78
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 81
    move-result-object p1

    .line 82
    sget-object p2, Lcom/google/android/libraries/places/internal/zzaos;->zzi:Lcom/google/android/libraries/places/internal/zzaos;

    .line 84
    const-string p3, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u180c\u0001\u0003\u1004\u0002\u0004\u1009\u0003"

    .line 86
    invoke-static {p2, p3, p1}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    move-result-object p1

    .line 90
    return-object p1

    .line 91
    :cond_7
    const/4 p1, 0x1

    .line 92
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method final synthetic zzc(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzb:I

    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzb:I

    .line 7
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzg:I

    .line 9
    return-void
.end method

.method final synthetic zzd(Lcom/google/android/libraries/places/internal/zzapl;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzh:Lcom/google/android/libraries/places/internal/zzapl;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzb:I

    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzf(I)V
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 3
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzf:I

    .line 5
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzb:I

    .line 7
    or-int/lit8 p1, p1, 0x2

    .line 9
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaos;->zzb:I

    .line 11
    return-void
.end method
