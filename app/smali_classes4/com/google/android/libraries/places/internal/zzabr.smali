.class public final Lcom/google/android/libraries/places/internal/zzabr;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzo:Lcom/google/android/libraries/places/internal/zzabr;

.field private static volatile zzp:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:Ljava/lang/String;

.field private zzf:I

.field private zzg:J

.field private zzh:F

.field private zzi:I

.field private zzj:Ljava/lang/String;

.field private zzk:Lcom/google/android/libraries/places/internal/zzbch;

.field private zzl:Z

.field private zzm:Z

.field private zzn:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzabr;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzabr;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzabr;->zzo:Lcom/google/android/libraries/places/internal/zzabr;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzabr;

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
    const-string v0, ""

    .line 6
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzabr;->zze:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzabr;->zzj:Ljava/lang/String;

    .line 10
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbch;->zzb:Lcom/google/android/libraries/places/internal/zzbch;

    .line 12
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzabr;->zzk:Lcom/google/android/libraries/places/internal/zzbch;

    .line 14
    return-void
.end method

.method static synthetic zza()Lcom/google/android/libraries/places/internal/zzabr;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzabr;->zzo:Lcom/google/android/libraries/places/internal/zzabr;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    sget-object p1, Lcom/google/android/libraries/places/internal/zzabr;->zzp:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez p1, :cond_1

    .line 25
    const-class p2, Lcom/google/android/libraries/places/internal/zzabr;

    .line 27
    monitor-enter p2

    .line 28
    :try_start_0
    sget-object p1, Lcom/google/android/libraries/places/internal/zzabr;->zzp:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez p1, :cond_0

    .line 32
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object p3, Lcom/google/android/libraries/places/internal/zzabr;->zzo:Lcom/google/android/libraries/places/internal/zzabr;

    .line 36
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object p1, Lcom/google/android/libraries/places/internal/zzabr;->zzp:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object p1, Lcom/google/android/libraries/places/internal/zzabr;->zzo:Lcom/google/android/libraries/places/internal/zzabr;

    .line 53
    return-object p1

    .line 54
    :cond_4
    new-instance p1, Lcom/google/android/libraries/places/internal/zzabq;

    .line 56
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzabq;-><init>([B)V

    .line 59
    return-object p1

    .line 60
    :cond_5
    new-instance p1, Lcom/google/android/libraries/places/internal/zzabr;

    .line 62
    invoke-direct {p1}, Lcom/google/android/libraries/places/internal/zzabr;-><init>()V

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
    const-string v3, "zzg"

    .line 74
    const-string v4, "zzh"

    .line 76
    const-string v5, "zzi"

    .line 78
    const-string v6, "zzj"

    .line 80
    const-string v7, "zzk"

    .line 82
    const-string v8, "zzl"

    .line 84
    const-string v9, "zzm"

    .line 86
    const-string v10, "zzn"

    .line 88
    sget-object v11, Lcom/google/android/libraries/places/internal/zzabt;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 90
    filled-new-array/range {v0 .. v11}, [Ljava/lang/Object;

    .line 93
    move-result-object p1

    .line 94
    sget-object p2, Lcom/google/android/libraries/places/internal/zzabr;->zzo:Lcom/google/android/libraries/places/internal/zzabr;

    .line 96
    const-string p3, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1004\u0001\u0003\u1002\u0002\u0004\u1001\u0003\u0005\u1004\u0004\u0006\u1008\u0005\u0007\u100a\u0006\u0008\u1007\u0007\t\u1007\u0008\n\u180c\t"

    .line 98
    invoke-static {p2, p3, p1}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    move-result-object p1

    .line 102
    return-object p1

    .line 103
    :cond_7
    const/4 p1, 0x1

    .line 104
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 107
    move-result-object p1

    .line 108
    return-object p1
.end method
