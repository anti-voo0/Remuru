.class public final Lcom/google/android/libraries/places/internal/zzbht;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzg:Lcom/google/android/libraries/places/internal/zzbht;

.field private static volatile zzh:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:Ljava/lang/String;

.field private zze:J

.field private zzf:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbht;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbht;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbht;->zzg:Lcom/google/android/libraries/places/internal/zzbht;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzbht;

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
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbht;->zzb:Ljava/lang/String;

    .line 8
    return-void
.end method

.method public static zzg()Lcom/google/android/libraries/places/internal/zzbht;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbht;->zzg:Lcom/google/android/libraries/places/internal/zzbht;

    .line 3
    return-object v0
.end method

.method static synthetic zzh()Lcom/google/android/libraries/places/internal/zzbht;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbht;->zzg:Lcom/google/android/libraries/places/internal/zzbht;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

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
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbht;->zzh:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez p1, :cond_1

    .line 25
    const-class p2, Lcom/google/android/libraries/places/internal/zzbht;

    .line 27
    monitor-enter p2

    .line 28
    :try_start_0
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbht;->zzh:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez p1, :cond_0

    .line 32
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object p3, Lcom/google/android/libraries/places/internal/zzbht;->zzg:Lcom/google/android/libraries/places/internal/zzbht;

    .line 36
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object p1, Lcom/google/android/libraries/places/internal/zzbht;->zzh:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    monitor-exit p2

    .line 45
    return-object p1

    .line 46
    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1

    .line 48
    :cond_1
    return-object p1

    .line 49
    :cond_2
    throw p3

    .line 50
    :cond_3
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbht;->zzg:Lcom/google/android/libraries/places/internal/zzbht;

    .line 52
    return-object p1

    .line 53
    :cond_4
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbhs;

    .line 55
    invoke-direct {p1, p3}, Lcom/google/android/libraries/places/internal/zzbhs;-><init>([B)V

    .line 58
    return-object p1

    .line 59
    :cond_5
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbht;

    .line 61
    invoke-direct {p1}, Lcom/google/android/libraries/places/internal/zzbht;-><init>()V

    .line 64
    return-object p1

    .line 65
    :cond_6
    const-string p1, "zzb"

    .line 67
    const-string p2, "zze"

    .line 69
    const-string p3, "zzf"

    .line 71
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 74
    move-result-object p1

    .line 75
    sget-object p2, Lcom/google/android/libraries/places/internal/zzbht;->zzg:Lcom/google/android/libraries/places/internal/zzbht;

    .line 77
    const-string p3, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\u0002\u0003\u0004"

    .line 79
    invoke-static {p2, p3, p1}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_7
    const/4 p1, 0x1

    .line 85
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 88
    move-result-object p1

    .line 89
    return-object p1
.end method

.method public final zzc()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbht;->zzb:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final zze()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/libraries/places/internal/zzbht;->zze:J

    .line 3
    return-wide v0
.end method

.method public final zzf()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbht;->zzf:I

    .line 3
    return v0
.end method
