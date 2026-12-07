.class public final Landroidx/media3/exoplayer/drm/v0;
.super Ljava/lang/Object;
.source "OfflineLicenseHelper.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final f:Landroidx/media3/common/m0;


# instance fields
.field private final a:Landroid/os/ConditionVariable;

.field private final b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

.field private final c:Landroid/os/HandlerThread;

.field private final d:Landroid/os/Handler;

.field private final e:Landroidx/media3/exoplayer/drm/q$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 6
    new-instance v1, Landroidx/media3/common/DrmInitData;

    .line 8
    const/4 v2, 0x0

    .line 9
    new-array v2, v2, [Landroidx/media3/common/DrmInitData$SchemeData;

    .line 11
    invoke-direct {v1, v2}, Landroidx/media3/common/DrmInitData;-><init>([Landroidx/media3/common/DrmInitData$SchemeData;)V

    .line 14
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    .line 17
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Landroidx/media3/exoplayer/drm/v0;->f:Landroidx/media3/common/m0;

    .line 23
    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;Landroidx/media3/exoplayer/drm/q$a;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 8
    new-instance p1, Landroid/os/HandlerThread;

    .line 10
    const-string v0, "ExoPlayer:OfflineLicenseHelper"

    .line 12
    invoke-direct {p1, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/v0;->c:Landroid/os/HandlerThread;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 20
    new-instance v0, Landroid/os/Handler;

    .line 22
    invoke-virtual {p1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 29
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->d:Landroid/os/Handler;

    .line 31
    new-instance v0, Landroid/os/ConditionVariable;

    .line 33
    invoke-direct {v0}, Landroid/os/ConditionVariable;-><init>()V

    .line 36
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->a:Landroid/os/ConditionVariable;

    .line 38
    new-instance v0, Landroidx/media3/exoplayer/drm/v0$a;

    .line 40
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/drm/v0$a;-><init>(Landroidx/media3/exoplayer/drm/v0;)V

    .line 43
    new-instance v1, Landroid/os/Handler;

    .line 45
    invoke-virtual {p1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 48
    move-result-object p1

    .line 49
    invoke-direct {v1, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 52
    invoke-virtual {p2, v1, v0}, Landroidx/media3/exoplayer/drm/q$a;->g(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/q;)V

    .line 55
    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/drm/v0;Landroidx/media3/exoplayer/drm/DrmSession;Lcom/google/common/util/concurrent/m2;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/DrmSession;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 7
    move-result-object v0

    .line 8
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_0

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 17
    invoke-interface {p1, v1}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 20
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 22
    invoke-virtual {v1}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->release()V

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    invoke-virtual {p2, v0}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    return-void

    .line 32
    :goto_1
    invoke-virtual {p2, v0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 35
    iget-object p2, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 37
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 40
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 42
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->release()V

    .line 45
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/drm/v0;Lcom/google/common/util/concurrent/m2;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 6
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->release()V

    .line 9
    const/4 p0, 0x0

    .line 10
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 18
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/drm/v0;Lcom/google/common/util/concurrent/m2;Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    invoke-interface {p2}, Landroidx/media3/exoplayer/drm/DrmSession;->g()[B

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p1, v0}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 13
    invoke-interface {p2, p0}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_1
    invoke-virtual {p1, v0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 23
    invoke-interface {p2, p0}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 26
    return-void

    .line 27
    :catchall_1
    move-exception p1

    .line 28
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 30
    invoke-interface {p2, p0}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 33
    throw p1
.end method

.method public static d(Landroidx/media3/exoplayer/drm/v0;I[BLcom/google/common/util/concurrent/m2;Landroidx/media3/common/m0;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 6
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v2, Landroidx/media3/exoplayer/analytics/j4;->c:Landroidx/media3/exoplayer/analytics/j4;

    .line 15
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->b(Landroid/os/Looper;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 20
    invoke-virtual {v0}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->prepare()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    :try_start_1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 25
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->E(I[B)V

    .line 28
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 30
    iget-object p2, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 32
    invoke-virtual {p1, p2, p4}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->c(Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/drm/DrmSession;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-virtual {p3, p1}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    :try_start_2
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 46
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;->release()V

    .line 49
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    :catchall_1
    move-exception p0

    .line 51
    invoke-virtual {p3, p0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 54
    return-void
.end method

.method public static e(Landroidx/media3/exoplayer/drm/v0;Lcom/google/common/util/concurrent/m2;Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    invoke-static {p2}, Landroidx/media3/exoplayer/drm/w0;->b(Landroidx/media3/exoplayer/drm/DrmSession;)Landroid/util/Pair;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-virtual {p1, v0}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 16
    invoke-interface {p2, p0}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    :try_start_1
    invoke-virtual {p1, v0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 24
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 26
    invoke-interface {p2, p0}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 29
    return-void

    .line 30
    :catchall_1
    move-exception p1

    .line 31
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->e:Landroidx/media3/exoplayer/drm/q$a;

    .line 33
    invoke-interface {p2, p0}, Landroidx/media3/exoplayer/drm/DrmSession;->e(Landroidx/media3/exoplayer/drm/q$a;)V

    .line 36
    throw p1
.end method

.method static synthetic f(Landroidx/media3/exoplayer/drm/v0;)Landroid/os/ConditionVariable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/v0;->a:Landroid/os/ConditionVariable;

    .line 3
    return-object p0
.end method

.method private g(I[BLandroidx/media3/common/m0;)Landroidx/media3/exoplayer/drm/DrmSession;
    .locals 7
    .param p2    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p3, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 9
    move-result-object v5

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->a:Landroid/os/ConditionVariable;

    .line 12
    invoke-virtual {v0}, Landroid/os/ConditionVariable;->close()V

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->d:Landroid/os/Handler;

    .line 17
    new-instance v1, Landroidx/media3/exoplayer/drm/r0;

    .line 19
    move-object v2, p0

    .line 20
    move v3, p1

    .line 21
    move-object v4, p2

    .line 22
    move-object v6, p3

    .line 23
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/drm/r0;-><init>(Landroidx/media3/exoplayer/drm/v0;I[BLcom/google/common/util/concurrent/m2;Landroidx/media3/common/m0;)V

    .line 26
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    :try_start_0
    invoke-virtual {v5}, Lcom/google/common/util/concurrent/m2;->get()Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroidx/media3/exoplayer/drm/DrmSession;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2

    .line 35
    iget-object p2, v2, Landroidx/media3/exoplayer/drm/v0;->a:Landroid/os/ConditionVariable;

    .line 37
    invoke-virtual {p2}, Landroid/os/ConditionVariable;->block()V

    .line 40
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 43
    move-result-object p2

    .line 44
    iget-object p3, v2, Landroidx/media3/exoplayer/drm/v0;->d:Landroid/os/Handler;

    .line 46
    new-instance v0, Landroidx/media3/exoplayer/drm/s0;

    .line 48
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/exoplayer/drm/s0;-><init>(Landroidx/media3/exoplayer/drm/v0;Landroidx/media3/exoplayer/drm/DrmSession;Lcom/google/common/util/concurrent/m2;)V

    .line 51
    invoke-virtual {p3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 54
    :try_start_1
    invoke-virtual {p2}, Lcom/google/common/util/concurrent/m2;->get()Ljava/lang/Object;

    .line 57
    move-result-object p3

    .line 58
    if-nez p3, :cond_0

    .line 60
    return-object p1

    .line 61
    :cond_0
    invoke-virtual {p2}, Lcom/google/common/util/concurrent/m2;->get()Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 67
    throw p1
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0

    .line 68
    :catch_0
    move-exception v0

    .line 69
    :goto_0
    move-object p1, v0

    .line 70
    goto :goto_1

    .line 71
    :catch_1
    move-exception v0

    .line 72
    goto :goto_0

    .line 73
    :goto_1
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 75
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 78
    throw p2

    .line 79
    :catch_2
    move-exception v0

    .line 80
    :goto_2
    move-object p1, v0

    .line 81
    goto :goto_3

    .line 82
    :catch_3
    move-exception v0

    .line 83
    goto :goto_2

    .line 84
    :goto_3
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 86
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 89
    throw p2
.end method

.method private h(I[BLandroidx/media3/common/m0;)[B
    .locals 1
    .param p2    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/drm/v0;->g(I[BLandroidx/media3/common/m0;)Landroidx/media3/exoplayer/drm/DrmSession;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 8
    move-result-object p2

    .line 9
    iget-object p3, p0, Landroidx/media3/exoplayer/drm/v0;->d:Landroid/os/Handler;

    .line 11
    new-instance v0, Landroidx/media3/exoplayer/drm/u0;

    .line 13
    invoke-direct {v0, p0, p2, p1}, Landroidx/media3/exoplayer/drm/u0;-><init>(Landroidx/media3/exoplayer/drm/v0;Lcom/google/common/util/concurrent/m2;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 16
    invoke-virtual {p3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    :try_start_0
    invoke-virtual {p2}, Lcom/google/common/util/concurrent/m2;->get()Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, [B

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    invoke-direct {p0}, Landroidx/media3/exoplayer/drm/v0;->r()V

    .line 31
    return-object p1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :catch_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :catch_1
    move-exception p1

    .line 37
    :goto_0
    :try_start_1
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 39
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 42
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    :goto_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/drm/v0;->r()V

    .line 46
    throw p1
.end method

.method public static k(Landroidx/media3/common/z0$f;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/z0$f;->a:Ljava/util/UUID;

    .line 3
    sget-object v1, Landroidx/media3/common/z;->v2:Ljava/util/UUID;

    .line 5
    invoke-virtual {v0, v1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 12
    iget-object v0, p0, Landroidx/media3/common/z0$f;->c:Landroid/net/Uri;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    iget-boolean v2, p0, Landroidx/media3/common/z0$f;->h:Z

    .line 23
    iget-object v3, p0, Landroidx/media3/common/z0$f;->e:Lcom/google/common/collect/m6;

    .line 25
    const/4 v5, 0x0

    .line 26
    move-object v4, p1

    .line 27
    move-object v6, p2

    .line 28
    invoke-static/range {v1 .. v6}, Landroidx/media3/exoplayer/drm/v0;->o(Ljava/lang/String;ZLjava/util/Map;Landroidx/media3/datasource/o$a;Ljava/util/Map;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static l(Ljava/lang/String;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;
    .locals 6

    .prologue
    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v3, p1

    .line 6
    move-object v5, p2

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/drm/v0;->o(Ljava/lang/String;ZLjava/util/Map;Landroidx/media3/datasource/o$a;Ljava/util/Map;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static m(Ljava/lang/String;ZLandroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;
    .locals 6

    .prologue
    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v5, p3

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/drm/v0;->o(Ljava/lang/String;ZLjava/util/Map;Landroidx/media3/datasource/o$a;Ljava/util/Map;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static n(Ljava/lang/String;ZLandroidx/media3/datasource/o$a;Ljava/util/Map;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;
    .locals 6
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Landroidx/media3/datasource/o$a;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/media3/exoplayer/drm/q$a;",
            ")",
            "Landroidx/media3/exoplayer/drm/v0;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v2, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move-object v3, p2

    .line 5
    move-object v4, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/drm/v0;->o(Ljava/lang/String;ZLjava/util/Map;Landroidx/media3/datasource/o$a;Ljava/util/Map;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static o(Ljava/lang/String;ZLjava/util/Map;Landroidx/media3/datasource/o$a;Ljava/util/Map;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/drm/v0;
    .locals 1
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/media3/datasource/o$a;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/media3/exoplayer/drm/q$a;",
            ")",
            "Landroidx/media3/exoplayer/drm/v0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/m0;

    .line 3
    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/drm/m0;-><init>(Ljava/lang/String;ZLandroidx/media3/datasource/o$a;)V

    .line 6
    if-eqz p2, :cond_0

    .line 8
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/util/Map$Entry;

    .line 28
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Ljava/lang/String;

    .line 34
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Ljava/lang/String;

    .line 40
    invoke-virtual {v0, p2, p1}, Landroidx/media3/exoplayer/drm/m0;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p0, Landroidx/media3/exoplayer/drm/v0;

    .line 46
    new-instance p1, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 48
    invoke-direct {p1}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;-><init>()V

    .line 51
    invoke-virtual {p1, p4}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->b(Ljava/util/Map;)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;

    .line 54
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$b;->a(Landroidx/media3/exoplayer/drm/p0;)Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;

    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1, p5}, Landroidx/media3/exoplayer/drm/v0;-><init>(Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager;Landroidx/media3/exoplayer/drm/q$a;)V

    .line 61
    return-object p0
.end method

.method private r()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/v0;->d:Landroid/os/Handler;

    .line 7
    new-instance v2, Landroidx/media3/exoplayer/drm/t0;

    .line 9
    invoke-direct {v2, p0, v0}, Landroidx/media3/exoplayer/drm/t0;-><init>(Landroidx/media3/exoplayer/drm/v0;Lcom/google/common/util/concurrent/m2;)V

    .line 12
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    :try_start_0
    invoke-virtual {v0}, Lcom/google/common/util/concurrent/m2;->get()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    return-void

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v0

    .line 22
    :goto_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 24
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 27
    throw v1
.end method


# virtual methods
.method public declared-synchronized i(Landroidx/media3/common/m0;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p1, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {p0, v0, v1, p1}, Landroidx/media3/exoplayer/drm/v0;->h(I[BLandroidx/media3/common/m0;)[B

    .line 17
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    monitor-exit p0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public declared-synchronized j([B)Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    sget-object v0, Landroidx/media3/exoplayer/drm/v0;->f:Landroidx/media3/common/m0;

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p0, v1, p1, v0}, Landroidx/media3/exoplayer/drm/v0;->g(I[BLandroidx/media3/common/m0;)Landroidx/media3/exoplayer/drm/DrmSession;

    .line 11
    move-result-object p1
    :try_end_1
    .catch Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    :try_start_2
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/v0;->d:Landroid/os/Handler;

    .line 18
    new-instance v2, Landroidx/media3/exoplayer/drm/q0;

    .line 20
    invoke-direct {v2, p0, v0, p1}, Landroidx/media3/exoplayer/drm/q0;-><init>(Landroidx/media3/exoplayer/drm/v0;Lcom/google/common/util/concurrent/m2;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 23
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 26
    :try_start_3
    invoke-virtual {v0}, Lcom/google/common/util/concurrent/m2;->get()Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroid/util/Pair;
    :try_end_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 32
    :try_start_4
    invoke-direct {p0}, Landroidx/media3/exoplayer/drm/v0;->r()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 35
    monitor-exit p0

    .line 36
    return-object p1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_2

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :catch_1
    move-exception p1

    .line 44
    :goto_0
    :try_start_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 49
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 50
    :goto_1
    :try_start_6
    invoke-direct {p0}, Landroidx/media3/exoplayer/drm/v0;->r()V

    .line 53
    throw p1

    .line 54
    :catch_2
    move-exception p1

    .line 55
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 58
    move-result-object v0

    .line 59
    instance-of v0, v0, Landroidx/media3/exoplayer/drm/KeysExpiredException;

    .line 61
    if-eqz v0, :cond_0

    .line 63
    const-wide/16 v0, 0x0

    .line 65
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 68
    move-result-object p1

    .line 69
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    move-result-object v0

    .line 73
    invoke-static {p1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 76
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 77
    monitor-exit p0

    .line 78
    return-object p1

    .line 79
    :cond_0
    :try_start_7
    throw p1

    .line 80
    :goto_2
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 81
    throw p1
.end method

.method public p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/v0;->c:Landroid/os/HandlerThread;

    .line 3
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 6
    return-void
.end method

.method public declared-synchronized q([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    sget-object v0, Landroidx/media3/exoplayer/drm/v0;->f:Landroidx/media3/common/m0;

    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {p0, v1, p1, v0}, Landroidx/media3/exoplayer/drm/v0;->h(I[BLandroidx/media3/common/m0;)[B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw p1
.end method

.method public declared-synchronized s([B)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    sget-object v0, Landroidx/media3/exoplayer/drm/v0;->f:Landroidx/media3/common/m0;

    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-direct {p0, v1, p1, v0}, Landroidx/media3/exoplayer/drm/v0;->h(I[BLandroidx/media3/common/m0;)[B

    .line 11
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit p0

    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw p1
.end method
