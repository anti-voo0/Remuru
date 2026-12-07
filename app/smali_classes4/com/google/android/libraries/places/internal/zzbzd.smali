.class final Lcom/google/android/libraries/places/internal/zzbzd;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field private static final zza:Ljava/util/logging/Logger;


# instance fields
.field private zzb:Z

.field private zzc:Ljava/util/ArrayDeque;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/internal/zzbzd;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbzd;->zza:Ljava/util/logging/Logger;

    .line 13
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private final zza()V
    .locals 8

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzc:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Ljava/lang/Runnable;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    :try_start_0
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    move-object v7, v0

    .line 18
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbzd;->zza:Ljava/util/logging/Logger;

    .line 20
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    const-string v1, "Exception while executing runnable "

    .line 28
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    move-result-object v6

    .line 32
    const-string v4, "io.grpc.internal.SerializeReentrantCallsDirectExecutor"

    .line 34
    const-string v5, "completeQueuedTasks"

    .line 36
    invoke-virtual/range {v2 .. v7}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 9

    .prologue
    .line 1
    const-string v0, "\'task\' must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    const-string v1, "Exception while executing runnable "

    .line 8
    iget-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzb:Z

    .line 10
    if-nez v0, :cond_3

    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzb:Z

    .line 15
    const/4 v2, 0x0

    .line 16
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzc:Ljava/util/ArrayDeque;

    .line 21
    if-eqz p1, :cond_0

    .line 23
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbzd;->zza()V

    .line 26
    :cond_0
    iput-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzb:Z

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    move-object v8, v0

    .line 31
    :try_start_1
    sget-object v3, Lcom/google/android/libraries/places/internal/zzbzd;->zza:Ljava/util/logging/Logger;

    .line 33
    sget-object v4, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 35
    const-string v5, "io.grpc.internal.SerializeReentrantCallsDirectExecutor"

    .line 37
    const-string v6, "execute"

    .line 39
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 46
    move-result v0

    .line 47
    add-int/lit8 v0, v0, 0x23

    .line 49
    new-instance v7, Ljava/lang/StringBuilder;

    .line 51
    invoke-direct {v7, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 54
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object v7

    .line 64
    invoke-virtual/range {v3 .. v8}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 67
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzc:Ljava/util/ArrayDeque;

    .line 69
    if-eqz p1, :cond_1

    .line 71
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbzd;->zza()V

    .line 74
    :cond_1
    iput-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzb:Z

    .line 76
    return-void

    .line 77
    :catchall_1
    move-exception v0

    .line 78
    move-object p1, v0

    .line 79
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzc:Ljava/util/ArrayDeque;

    .line 81
    if-nez v0, :cond_2

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbzd;->zza()V

    .line 87
    :goto_0
    iput-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzb:Z

    .line 89
    throw p1

    .line 90
    :cond_3
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzc:Ljava/util/ArrayDeque;

    .line 92
    if-nez v0, :cond_4

    .line 94
    new-instance v0, Ljava/util/ArrayDeque;

    .line 96
    const/4 v1, 0x4

    .line 97
    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 100
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzc:Ljava/util/ArrayDeque;

    .line 102
    :cond_4
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbzd;->zzc:Ljava/util/ArrayDeque;

    .line 104
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 107
    return-void
.end method
