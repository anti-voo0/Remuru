.class public final Lcom/google/android/libraries/places/internal/zzbhv;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzo:Lcom/google/android/libraries/places/internal/zzbhv;

.field private static volatile zzp:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:Ljava/lang/String;

.field private zzf:Ljava/lang/String;

.field private zzg:Ljava/lang/String;

.field private zzh:Ljava/lang/String;

.field private zzi:Ljava/lang/String;

.field private zzj:Ljava/lang/String;

.field private zzk:Ljava/lang/String;

.field private zzl:Lcom/google/android/libraries/places/internal/zzbdw;

.field private zzm:Lcom/google/android/libraries/places/internal/zzbdw;

.field private zzn:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbhv;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbhv;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbhv;->zzo:Lcom/google/android/libraries/places/internal/zzbhv;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzbhv;

    .line 10
    invoke-static {v1, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbx(Ljava/lang/Class;Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbdm;-><init>()V

    .line 4
    const-string v0, ""

    .line 6
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zze:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzf:Ljava/lang/String;

    .line 10
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzg:Ljava/lang/String;

    .line 12
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzh:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzi:Ljava/lang/String;

    .line 16
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzj:Ljava/lang/String;

    .line 18
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzk:Ljava/lang/String;

    .line 20
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbE()Lcom/google/android/libraries/places/internal/zzbdw;

    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzl:Lcom/google/android/libraries/places/internal/zzbdw;

    .line 26
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbE()Lcom/google/android/libraries/places/internal/zzbdw;

    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzm:Lcom/google/android/libraries/places/internal/zzbdw;

    .line 32
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbhv;->zzn:Ljava/lang/String;

    .line 34
    return-void
.end method

.method static synthetic zzc()Lcom/google/android/libraries/places/internal/zzbhv;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbhv;->zzo:Lcom/google/android/libraries/places/internal/zzbhv;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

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
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbhv;->zzp:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez p1, :cond_1

    .line 25
    const-class p2, Lcom/google/android/libraries/places/internal/zzbhv;

    .line 27
    monitor-enter p2

    .line 28
    :try_start_0
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbhv;->zzp:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez p1, :cond_0

    .line 32
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object p3, Lcom/google/android/libraries/places/internal/zzbhv;->zzo:Lcom/google/android/libraries/places/internal/zzbhv;

    .line 36
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object p1, Lcom/google/android/libraries/places/internal/zzbhv;->zzp:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbhv;->zzo:Lcom/google/android/libraries/places/internal/zzbhv;

    .line 53
    return-object p1

    .line 54
    :cond_4
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbhu;

    .line 56
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzbhu;-><init>([B)V

    .line 59
    return-object p1

    .line 60
    :cond_5
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbhv;

    .line 62
    invoke-direct {p1}, Lcom/google/android/libraries/places/internal/zzbhv;-><init>()V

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
    filled-new-array/range {v0 .. v10}, [Ljava/lang/Object;

    .line 91
    move-result-object p1

    .line 92
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbhv;->zzo:Lcom/google/android/libraries/places/internal/zzbhv;

    .line 94
    const-string p3, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0002\u0000\u0001\u0004\u0002\u0208\u0003\u0208\u0004\u0208\u0005\u0208\u0006\u0208\u0007\u0208\u0008\u0208\t\u021a\n\u021a\u000b\u0208"

    .line 96
    invoke-static {p2, p3, p1}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_7
    const/4 p1, 0x1

    .line 102
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method
