.class public final Lcom/google/android/libraries/places/internal/zzaqc;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzp:Lcom/google/android/libraries/places/internal/zzaqc;

.field private static volatile zzq:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:I

.field private zzf:Ljava/lang/String;

.field private zzg:Z

.field private zzh:D

.field private zzi:I

.field private zzj:Lcom/google/android/libraries/places/internal/zzbdu;

.field private zzk:Z

.field private zzl:Lcom/google/android/libraries/places/internal/zzapl;

.field private zzm:Lcom/google/android/libraries/places/internal/zzaqa;

.field private zzn:Lcom/google/android/libraries/places/internal/zzaqq;

.field private zzo:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaqc;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzaqc;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaqc;->zzp:Lcom/google/android/libraries/places/internal/zzaqc;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzaqc;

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
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzf:Ljava/lang/String;

    .line 8
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbB()Lcom/google/android/libraries/places/internal/zzbdu;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzj:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 14
    return-void
.end method

.method public static zza()Lcom/google/android/libraries/places/internal/zzapy;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaqc;->zzp:Lcom/google/android/libraries/places/internal/zzaqc;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbt()Lcom/google/android/libraries/places/internal/zzbdg;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/libraries/places/internal/zzapy;

    .line 9
    return-object v0
.end method

.method static synthetic zzm()Lcom/google/android/libraries/places/internal/zzaqc;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaqc;->zzp:Lcom/google/android/libraries/places/internal/zzaqc;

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
    sget-object p1, Lcom/google/android/libraries/places/internal/zzaqc;->zzq:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez p1, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzaqc;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object p1, Lcom/google/android/libraries/places/internal/zzaqc;->zzq:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez p1, :cond_0

    .line 32
    new-instance p1, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaqc;->zzp:Lcom/google/android/libraries/places/internal/zzaqc;

    .line 36
    invoke-direct {p1, v0}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object p1, Lcom/google/android/libraries/places/internal/zzaqc;->zzq:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object p1, Lcom/google/android/libraries/places/internal/zzaqc;->zzp:Lcom/google/android/libraries/places/internal/zzaqc;

    .line 53
    return-object p1

    .line 54
    :cond_4
    new-instance p1, Lcom/google/android/libraries/places/internal/zzapy;

    .line 56
    invoke-direct {p1, v1}, Lcom/google/android/libraries/places/internal/zzapy;-><init>([B)V

    .line 59
    return-object p1

    .line 60
    :cond_5
    new-instance p1, Lcom/google/android/libraries/places/internal/zzaqc;

    .line 62
    invoke-direct {p1}, Lcom/google/android/libraries/places/internal/zzaqc;-><init>()V

    .line 65
    return-object p1

    .line 66
    :cond_6
    const-string v0, "zzb"

    .line 68
    const-string v1, "zze"

    .line 70
    sget-object v2, Lcom/google/android/libraries/places/internal/zzaqb;->zza:Lcom/google/android/libraries/places/internal/zzbds;

    .line 72
    const-string v3, "zzf"

    .line 74
    const-string v4, "zzg"

    .line 76
    const-string v5, "zzh"

    .line 78
    const-string v6, "zzi"

    .line 80
    const-string v7, "zzj"

    .line 82
    const-string v8, "zzk"

    .line 84
    const-string v9, "zzl"

    .line 86
    const-string v10, "zzm"

    .line 88
    const-string v11, "zzn"

    .line 90
    const-string v12, "zzo"

    .line 92
    filled-new-array/range {v0 .. v12}, [Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaqc;->zzp:Lcom/google/android/libraries/places/internal/zzaqc;

    .line 98
    const-string v1, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001\u180c\u0000\u0002\u1008\u0001\u0003\u1007\u0002\u0004\u1000\u0003\u0005\u1004\u0004\u0006\'\u0007\u1007\u0005\u0008\u1009\u0006\t\u1009\u0007\n\u1009\u0008\u000b\u1007\t"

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

.method final synthetic zzc(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 7
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzf:Ljava/lang/String;

    .line 9
    return-void
.end method

.method final synthetic zzd(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 7
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzg:Z

    .line 9
    return-void
.end method

.method final synthetic zze(D)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 3
    or-int/lit8 v0, v0, 0x8

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 7
    iput-wide p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzh:D

    .line 9
    return-void
.end method

.method final synthetic zzf(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 3
    or-int/lit8 v0, v0, 0x10

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 7
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzi:I

    .line 9
    return-void
.end method

.method final synthetic zzg(Ljava/lang/Iterable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzj:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 3
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzbdw;->zza()Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbC(Lcom/google/android/libraries/places/internal/zzbdu;)Lcom/google/android/libraries/places/internal/zzbdu;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzj:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzj:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 17
    invoke-static {p1, v0}, Lcom/google/android/libraries/places/internal/zzbbu;->zzbm(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 20
    return-void
.end method

.method final synthetic zzh(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 3
    or-int/lit8 v0, v0, 0x20

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 7
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzk:Z

    .line 9
    return-void
.end method

.method final synthetic zzi(Lcom/google/android/libraries/places/internal/zzapl;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzl:Lcom/google/android/libraries/places/internal/zzapl;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzj(Lcom/google/android/libraries/places/internal/zzaqa;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzm:Lcom/google/android/libraries/places/internal/zzaqa;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 8
    or-int/lit16 p1, p1, 0x80

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzk(Lcom/google/android/libraries/places/internal/zzaqq;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzn:Lcom/google/android/libraries/places/internal/zzaqq;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzl(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 3
    or-int/lit16 v0, v0, 0x200

    .line 5
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 7
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzo:Z

    .line 9
    return-void
.end method

.method final synthetic zzn(I)V
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 3
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zze:I

    .line 5
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 7
    or-int/lit8 p1, p1, 0x1

    .line 9
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzaqc;->zzb:I

    .line 11
    return-void
.end method
