.class final Lcom/google/android/libraries/places/internal/zzbuf;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field final synthetic zza:Lcom/google/android/libraries/places/internal/zzbvi;


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzbvi;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbuf;->zza:Lcom/google/android/libraries/places/internal/zzbvi;

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    return-void
.end method


# virtual methods
.method public final uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 7

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzbuf;->zza:Lcom/google/android/libraries/places/internal/zzbvi;

    .line 3
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbvi;->zza:Ljava/util/logging/Logger;

    .line 5
    sget-object v1, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 7
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbvi;->zzc()Lcom/google/android/libraries/places/internal/zzbkq;

    .line 10
    move-result-object v2

    .line 11
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 18
    move-result v3

    .line 19
    new-instance v4, Ljava/lang/StringBuilder;

    .line 21
    add-int/lit8 v3, v3, 0x3b

    .line 23
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 26
    const-string v6, "["

    .line 28
    const-string v3, "] Uncaught exception in the SynchronizationContext. Panic!"

    .line 30
    invoke-static {v4, v6, v2, v3}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v4

    .line 34
    const-string v2, "io.grpc.internal.ManagedChannelImpl$3"

    .line 36
    const-string v3, "uncaughtException"

    .line 38
    move-object v5, p2

    .line 39
    invoke-virtual/range {v0 .. v5}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    :try_start_0
    invoke-virtual {p1, v5}, Lcom/google/android/libraries/places/internal/zzbvi;->zzh(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object v5, v0

    .line 48
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzbuf;->zza:Lcom/google/android/libraries/places/internal/zzbvi;

    .line 50
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbvi;->zza:Ljava/util/logging/Logger;

    .line 52
    sget-object v1, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 54
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbvi;->zzc()Lcom/google/android/libraries/places/internal/zzbkq;

    .line 57
    move-result-object p1

    .line 58
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 65
    move-result p2

    .line 66
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    add-int/lit8 p2, p2, 0x25

    .line 70
    invoke-direct {v2, p2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 73
    const-string p2, "] Uncaught exception while panicking"

    .line 75
    invoke-static {v2, v6, p1, p2}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    move-result-object v4

    .line 79
    const-string v2, "io.grpc.internal.ManagedChannelImpl$3"

    .line 81
    const-string v3, "uncaughtException"

    .line 83
    invoke-virtual/range {v0 .. v5}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 86
    return-void
.end method
