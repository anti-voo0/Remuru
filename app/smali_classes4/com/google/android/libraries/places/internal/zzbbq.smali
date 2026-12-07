.class public final Lcom/google/android/libraries/places/internal/zzbbq;
.super Lcom/google/android/libraries/places/internal/zzbdm;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbeu;


# static fields
.field private static final zzw:Lcom/google/android/libraries/places/internal/zzbbq;

.field private static volatile zzx:Lcom/google/android/libraries/places/internal/zzbfb;


# instance fields
.field private zzb:I

.field private zze:Ljava/lang/String;

.field private zzf:Ljava/lang/String;

.field private zzg:Ljava/lang/String;

.field private zzh:I

.field private zzi:Ljava/lang/String;

.field private zzj:Z

.field private zzk:D

.field private zzl:I

.field private zzm:I

.field private zzn:Ljava/lang/String;

.field private zzo:Lcom/google/android/libraries/places/internal/zzbdu;

.field private zzp:Z

.field private zzq:Lcom/google/android/libraries/places/internal/zzbbl;

.field private zzr:Lcom/google/android/libraries/places/internal/zzbbn;

.field private zzs:Lcom/google/android/libraries/places/internal/zzbbj;

.field private zzt:Lcom/google/android/libraries/places/internal/zzbau;

.field private zzu:Lcom/google/android/libraries/places/internal/zzbbp;

.field private zzv:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbbq;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbbq;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzw:Lcom/google/android/libraries/places/internal/zzbbq;

    .line 8
    const-class v1, Lcom/google/android/libraries/places/internal/zzbbq;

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
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zze:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzf:Ljava/lang/String;

    .line 10
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzg:Ljava/lang/String;

    .line 12
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzi:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzn:Ljava/lang/String;

    .line 16
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbB()Lcom/google/android/libraries/places/internal/zzbdu;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzo:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 22
    return-void
.end method

.method public static zza()Lcom/google/android/libraries/places/internal/zzbbh;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzw:Lcom/google/android/libraries/places/internal/zzbbq;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzbt()Lcom/google/android/libraries/places/internal/zzbdg;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbbh;

    .line 9
    return-object v0
.end method

.method public static zzc()Lcom/google/android/libraries/places/internal/zzbbq;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzw:Lcom/google/android/libraries/places/internal/zzbbq;

    .line 3
    return-object v0
.end method

.method static synthetic zzs()Lcom/google/android/libraries/places/internal/zzbbq;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzw:Lcom/google/android/libraries/places/internal/zzbbq;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final zzb(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzx:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-class v1, Lcom/google/android/libraries/places/internal/zzbbq;

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzx:Lcom/google/android/libraries/places/internal/zzbfb;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdh;

    .line 34
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbbq;->zzw:Lcom/google/android/libraries/places/internal/zzbbq;

    .line 36
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbdh;-><init>(Lcom/google/android/libraries/places/internal/zzbdm;)V

    .line 39
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzx:Lcom/google/android/libraries/places/internal/zzbfb;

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
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbbq;->zzw:Lcom/google/android/libraries/places/internal/zzbbq;

    .line 52
    return-object v0

    .line 53
    :cond_4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbbh;

    .line 55
    invoke-direct {v0, v2}, Lcom/google/android/libraries/places/internal/zzbbh;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbbq;

    .line 61
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbbq;-><init>()V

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
    const-string v6, "zzh"

    .line 75
    const-string v7, "zzi"

    .line 77
    const-string v8, "zzj"

    .line 79
    const-string v9, "zzk"

    .line 81
    const-string v10, "zzl"

    .line 83
    const-string v11, "zzo"

    .line 85
    const-string v12, "zzp"

    .line 87
    const-string v13, "zzq"

    .line 89
    const-string v14, "zzr"

    .line 91
    const-string v15, "zzs"

    .line 93
    const-string v16, "zzt"

    .line 95
    const-string v17, "zzu"

    .line 97
    const-string v18, "zzm"

    .line 99
    const-string v19, "zzn"

    .line 101
    const-string v20, "zzv"

    .line 103
    filled-new-array/range {v2 .. v20}, [Ljava/lang/Object;

    .line 106
    move-result-object v0

    .line 107
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbbq;->zzw:Lcom/google/android/libraries/places/internal/zzbbq;

    .line 109
    const-string v2, "\u0000\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0001\u0000\u0001\u0208\u0002\u0208\u0003\u0208\u0004\u000c\u0006\u0208\u0007\u0007\t\u0000\n\u0004\u000b,\u000c\u0007\r\u1009\u0000\u000e\u1009\u0001\u000f\u1009\u0002\u0010\u1009\u0003\u0011\u1009\u0004\u0012\u0004\u0013\u0208\u0014\u0007"

    .line 111
    invoke-static {v1, v2, v0}, Lcom/google/android/libraries/places/internal/zzbdm;->zzby(Lcom/google/android/libraries/places/internal/zzbet;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    move-result-object v0

    .line 115
    return-object v0

    .line 116
    :cond_7
    const/4 v0, 0x1

    .line 117
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 120
    move-result-object v0

    .line 121
    return-object v0
.end method

.method final synthetic zzd(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zze:Ljava/lang/String;

    .line 6
    return-void
.end method

.method final synthetic zze(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzf:Ljava/lang/String;

    .line 6
    return-void
.end method

.method final synthetic zzf(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzg:Ljava/lang/String;

    .line 3
    return-void
.end method

.method final synthetic zzg(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzi:Ljava/lang/String;

    .line 3
    return-void
.end method

.method final synthetic zzh(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzj:Z

    .line 3
    return-void
.end method

.method final synthetic zzi(D)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzk:D

    .line 3
    return-void
.end method

.method final synthetic zzj(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzl:I

    .line 3
    return-void
.end method

.method final synthetic zzk(Ljava/lang/Iterable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzo:Lcom/google/android/libraries/places/internal/zzbdu;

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
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzo:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 15
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object p1

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbak;

    .line 31
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzo:Lcom/google/android/libraries/places/internal/zzbdu;

    .line 33
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzbak;->zza()I

    .line 36
    move-result v0

    .line 37
    invoke-interface {v1, v0}, Lcom/google/android/libraries/places/internal/zzbdu;->zzh(I)V

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
.end method

.method final synthetic zzl(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzp:Z

    .line 3
    return-void
.end method

.method final synthetic zzm(Lcom/google/android/libraries/places/internal/zzbbl;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzq:Lcom/google/android/libraries/places/internal/zzbbl;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzn(Lcom/google/android/libraries/places/internal/zzbbn;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzr:Lcom/google/android/libraries/places/internal/zzbbn;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzo(Lcom/google/android/libraries/places/internal/zzbbj;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzs:Lcom/google/android/libraries/places/internal/zzbbj;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzp(Lcom/google/android/libraries/places/internal/zzbau;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzt:Lcom/google/android/libraries/places/internal/zzbau;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzq(Lcom/google/android/libraries/places/internal/zzbbp;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzu:Lcom/google/android/libraries/places/internal/zzbbp;

    .line 6
    iget p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 10
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzb:I

    .line 12
    return-void
.end method

.method final synthetic zzr(Z)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzv:Z

    .line 4
    return-void
.end method

.method final synthetic zzt(I)V
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p1, p1, -0x2

    .line 3
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzbbq;->zzh:I

    .line 5
    return-void
.end method
