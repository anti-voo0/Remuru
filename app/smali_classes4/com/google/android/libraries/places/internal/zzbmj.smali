.class public final Lcom/google/android/libraries/places/internal/zzbmj;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:I

.field private final zzb:Lcom/google/android/libraries/places/internal/zzbmy;

.field private final zzc:Lcom/google/android/libraries/places/internal/zzbno;

.field private final zzd:Lcom/google/android/libraries/places/internal/zzbmp;

.field private final zze:Ljava/util/concurrent/ScheduledExecutorService;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final zzf:Lcom/google/android/libraries/places/internal/zzbir;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final zzg:Ljava/util/concurrent/Executor;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final zzh:Lcom/google/android/libraries/places/internal/zzbmh;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final zzi:Lcom/google/android/libraries/places/internal/zzbmu;
    .annotation runtime Ltb/h;
    .end annotation
.end field


# direct methods
.method synthetic constructor <init>(Lcom/google/android/libraries/places/internal/zzbmi;[B)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzk()Ljava/lang/Integer;

    .line 7
    move-result-object p2

    .line 8
    const-string v0, "defaultPort not set"

    .line 10
    invoke-static {p2, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result p2

    .line 17
    iput p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zza:I

    .line 19
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzl()Lcom/google/android/libraries/places/internal/zzbmy;

    .line 22
    move-result-object p2

    .line 23
    const-string v0, "proxyDetector not set"

    .line 25
    invoke-static {p2, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    check-cast p2, Lcom/google/android/libraries/places/internal/zzbmy;

    .line 30
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzb:Lcom/google/android/libraries/places/internal/zzbmy;

    .line 32
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzm()Lcom/google/android/libraries/places/internal/zzbno;

    .line 35
    move-result-object p2

    .line 36
    const-string v0, "syncContext not set"

    .line 38
    invoke-static {p2, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzc:Lcom/google/android/libraries/places/internal/zzbno;

    .line 43
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzn()Lcom/google/android/libraries/places/internal/zzbmp;

    .line 46
    move-result-object p2

    .line 47
    const-string v0, "serviceConfigParser not set"

    .line 49
    invoke-static {p2, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzd:Lcom/google/android/libraries/places/internal/zzbmp;

    .line 54
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzo()Ljava/util/concurrent/ScheduledExecutorService;

    .line 57
    move-result-object p2

    .line 58
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zze:Ljava/util/concurrent/ScheduledExecutorService;

    .line 60
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzp()Lcom/google/android/libraries/places/internal/zzbir;

    .line 63
    move-result-object p2

    .line 64
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzf:Lcom/google/android/libraries/places/internal/zzbir;

    .line 66
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzq()Ljava/util/concurrent/Executor;

    .line 69
    move-result-object p2

    .line 70
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzg:Ljava/util/concurrent/Executor;

    .line 72
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzr()Lcom/google/android/libraries/places/internal/zzbmh;

    .line 75
    move-result-object p2

    .line 76
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzh:Lcom/google/android/libraries/places/internal/zzbmh;

    .line 78
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmi;->zzs()Lcom/google/android/libraries/places/internal/zzbmu;

    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzi:Lcom/google/android/libraries/places/internal/zzbmu;

    .line 84
    return-void
.end method

.method public static zzg()Lcom/google/android/libraries/places/internal/zzbmi;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbmi;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbmi;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/b0;->c(Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "defaultPort"

    .line 7
    iget v2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zza:I

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->d(Ljava/lang/String;I)Lcom/google/common/base/b0$b;

    .line 12
    const-string v1, "proxyDetector"

    .line 14
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzb:Lcom/google/android/libraries/places/internal/zzbmy;

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 19
    const-string v1, "syncContext"

    .line 21
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzc:Lcom/google/android/libraries/places/internal/zzbno;

    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 26
    const-string v1, "serviceConfigParser"

    .line 28
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzd:Lcom/google/android/libraries/places/internal/zzbmp;

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 33
    const-string v1, "customArgs"

    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 39
    const-string v1, "scheduledExecutorService"

    .line 41
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zze:Ljava/util/concurrent/ScheduledExecutorService;

    .line 43
    invoke-virtual {v0, v1, v3}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 46
    const-string v1, "channelLogger"

    .line 48
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzf:Lcom/google/android/libraries/places/internal/zzbir;

    .line 50
    invoke-virtual {v0, v1, v3}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 53
    const-string v1, "executor"

    .line 55
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzg:Ljava/util/concurrent/Executor;

    .line 57
    invoke-virtual {v0, v1, v3}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 60
    const-string v1, "overrideAuthority"

    .line 62
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 65
    const-string v1, "metricRecorder"

    .line 67
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzh:Lcom/google/android/libraries/places/internal/zzbmh;

    .line 69
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 72
    const-string v1, "nameResolverRegistry"

    .line 74
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzi:Lcom/google/android/libraries/places/internal/zzbmu;

    .line 76
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 79
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->toString()Ljava/lang/String;

    .line 82
    move-result-object v0

    .line 83
    return-object v0
.end method

.method public final zza()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zza:I

    .line 3
    return v0
.end method

.method public final zzb()Lcom/google/android/libraries/places/internal/zzbmy;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzb:Lcom/google/android/libraries/places/internal/zzbmy;

    .line 3
    return-object v0
.end method

.method public final zzc()Lcom/google/android/libraries/places/internal/zzbno;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzc:Lcom/google/android/libraries/places/internal/zzbno;

    .line 3
    return-object v0
.end method

.method public final zzd()Ljava/util/concurrent/ScheduledExecutorService;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zze:Ljava/util/concurrent/ScheduledExecutorService;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "ScheduledExecutorService not set in Builder"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public final zze()Lcom/google/android/libraries/places/internal/zzbmp;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzd:Lcom/google/android/libraries/places/internal/zzbmp;

    .line 3
    return-object v0
.end method

.method public final zzf()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbmj;->zzg:Ljava/util/concurrent/Executor;

    .line 3
    return-object v0
.end method
