.class public final Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;
.super Ljava/lang/Object;
.source "AudioTrackAudioOutput.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioOutput;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;,
        Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;,
        Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;,
        Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;,
        Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$InvalidAudioTrackTimestampException;
    }
.end annotation


# static fields
.field private static final t:Ljava/lang/String;

.field private static final u:I = -0x20

.field private static final v:I = 0x14

.field private static final w:Ljava/lang/Object;

.field private static x:Ljava/util/concurrent/ScheduledExecutorService;
    .annotation build Landroidx/annotation/b0;
        value = "releaseExecutorLock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private static y:I
    .annotation build Landroidx/annotation/b0;
        value = "releaseExecutorLock"
    .end annotation
.end field


# instance fields
.field private final a:Landroid/media/AudioTrack;

.field private final b:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

.field private final c:F

.field private final d:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final f:Landroidx/media3/exoplayer/audio/f1;

.field private final g:Z

.field private final h:I

.field private final i:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final j:Landroidx/media3/common/util/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b0<",
            "Landroidx/media3/exoplayer/audio/AudioOutput$a;",
            ">;"
        }
    .end annotation
.end field

.field private k:Z

.field private l:J

.field private m:J

.field private n:J

.field private o:Ljava/nio/ByteBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:I

.field private q:I

.field private r:I

.field private s:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "AudioTrackAudioOutput"

    sput-object v0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->t:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->w:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;FLandroidx/media3/common/util/k;)V
    .locals 7
    .param p3    # Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->b:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 5
    iput p4, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->c:F

    .line 6
    iput-object p3, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->d:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;

    .line 7
    new-instance p4, Landroidx/media3/common/util/b0;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-direct {p4, v0}, Landroidx/media3/common/util/b0;-><init>(Ljava/lang/Thread;)V

    iput-object p4, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->j:Landroidx/media3/common/util/b0;

    .line 8
    iget p4, p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    invoke-static {p4}, Landroidx/media3/common/util/r1;->p1(I)Z

    move-result p4

    iput-boolean p4, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->g:Z

    if-eqz p4, :cond_0

    .line 9
    iget p4, p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    invoke-static {p4}, Ljava/lang/Integer;->bitCount(I)I

    move-result p4

    .line 10
    iget v0, p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 11
    invoke-static {v0}, Landroidx/media3/common/util/r1;->j0(I)I

    move-result v0

    mul-int/2addr v0, p4

    .line 12
    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h:I

    goto :goto_0

    :cond_0
    const/4 p4, -0x1

    .line 13
    iput p4, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h:I

    .line 14
    :goto_0
    new-instance v0, Landroidx/media3/exoplayer/audio/f1;

    new-instance v1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;

    const/4 p4, 0x0

    invoke-direct {v1, p0, p4}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;-><init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$a;)V

    iget v4, p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    iget v5, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h:I

    iget v6, p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    move-object v3, p1

    move-object v2, p5

    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/audio/f1;-><init>(Landroidx/media3/exoplayer/audio/f1$a;Landroidx/media3/common/util/k;Landroid/media/AudioTrack;III)V

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    if-eqz p3, :cond_1

    .line 15
    new-instance p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;

    invoke-direct {p1, v3, p3, p4}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;-><init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$a;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->e:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;

    .line 16
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->v()Z

    move-result p1

    if-eqz p1, :cond_2

    new-instance p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;

    invoke-direct {p1, p0, p4}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;-><init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$a;)V

    move-object p4, p1

    :cond_2
    iput-object p4, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->i:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;

    return-void
.end method

.method public constructor <init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;Landroidx/media3/common/util/k;)V
    .locals 6
    .param p3    # Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/high16 v4, 0x41000000    # 8.0f

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p4

    .line 1
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;-><init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;FLandroidx/media3/common/util/k;)V

    return-void
.end method

.method private A()J
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->l:J

    .line 7
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h:I

    .line 9
    int-to-long v2, v2

    .line 10
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/common/util/r1;->r(JJ)J

    .line 13
    move-result-wide v0

    .line 14
    return-wide v0

    .line 15
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->m:J

    .line 17
    return-wide v0
.end method

.method private B(J)Z
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {p1}, Landroid/media/AudioTrack;->getUnderrunCount()I

    .line 6
    move-result p1

    .line 7
    iget p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->r:I

    .line 9
    if-le p1, p2, :cond_0

    .line 11
    const/4 p2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p2, 0x0

    .line 14
    :goto_0
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->r:I

    .line 16
    return p2
.end method

.method private static C(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x6

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/16 v0, -0x20

    .line 6
    if-ne p0, v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method private D()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->j:Landroidx/media3/common/util/b0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/b0;->k()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->A()J

    .line 12
    move-result-wide v0

    .line 13
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->B(J)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->j:Landroidx/media3/common/util/b0;

    .line 21
    new-instance v1, Landroidx/media3/exoplayer/audio/l0;

    .line 23
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 26
    const/4 v2, -0x1

    .line 27
    invoke-virtual {v0, v2, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 30
    :cond_0
    return-void
.end method

.method private static E(Landroid/media/AudioTrack;Landroidx/media3/common/util/b0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/AudioTrack;",
            "Landroidx/media3/common/util/b0<",
            "Landroidx/media3/exoplayer/audio/AudioOutput$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/common/util/r1;->J()Landroid/os/Handler;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->w:Ljava/lang/Object;

    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    sget-object v2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->x:Ljava/util/concurrent/ScheduledExecutorService;

    .line 10
    if-nez v2, :cond_0

    .line 12
    const-string v2, "ExoPlayer:AudioTrackReleaseThread"

    .line 14
    invoke-static {v2}, Landroidx/media3/common/util/r1;->P1(Ljava/lang/String;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    move-result-object v2

    .line 18
    sput-object v2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->x:Ljava/util/concurrent/ScheduledExecutorService;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    sget v2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->y:I

    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 27
    sput v2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->y:I

    .line 29
    sget-object v2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->x:Ljava/util/concurrent/ScheduledExecutorService;

    .line 31
    new-instance v3, Landroidx/media3/exoplayer/audio/o0;

    .line 33
    invoke-direct {v3, p0, v0, p1}, Landroidx/media3/exoplayer/audio/o0;-><init>(Landroid/media/AudioTrack;Landroid/os/Handler;Landroidx/media3/common/util/b0;)V

    .line 36
    sget-object p0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 38
    const-wide/16 v4, 0x14

    .line 40
    invoke-interface {v2, v3, v4, v5, p0}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 43
    monitor-exit v1

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0
.end method

.method private F(Landroid/media/AudioTrack;Ljava/nio/ByteBuffer;J)I
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/nio/Buffer;->remaining()I

    .line 4
    move-result v2

    .line 5
    const-wide/16 v0, 0x3e8

    .line 7
    mul-long v4, p3, v0

    .line 9
    const/4 v3, 0x1

    .line 10
    move-object v0, p1

    .line 11
    move-object v1, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;IIJ)I

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public static a(Landroid/media/AudioTrack;Landroid/os/Handler;Landroidx/media3/common/util/b0;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/media/AudioTrack;->flush()V

    .line 5
    invoke-virtual {p0}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Thread;->isAlive()Z

    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 22
    new-instance p0, Landroidx/media3/exoplayer/audio/n0;

    .line 24
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/audio/n0;-><init>(Landroidx/media3/common/util/b0;)V

    .line 27
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 30
    :cond_0
    sget-object p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->w:Ljava/lang/Object;

    .line 32
    monitor-enter p0

    .line 33
    :try_start_1
    sget p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->y:I

    .line 35
    add-int/lit8 p1, p1, -0x1

    .line 37
    sput p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->y:I

    .line 39
    if-nez p1, :cond_1

    .line 41
    sget-object p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->x:Ljava/util/concurrent/ScheduledExecutorService;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 49
    sput-object v0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->x:Ljava/util/concurrent/ScheduledExecutorService;

    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    :goto_0
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw p1

    .line 58
    :catchall_1
    move-exception p0

    .line 59
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_2

    .line 73
    new-instance v1, Landroidx/media3/exoplayer/audio/n0;

    .line 75
    invoke-direct {v1, p2}, Landroidx/media3/exoplayer/audio/n0;-><init>(Landroidx/media3/common/util/b0;)V

    .line 78
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 81
    :cond_2
    sget-object p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->w:Ljava/lang/Object;

    .line 83
    monitor-enter p1

    .line 84
    :try_start_2
    sget p2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->y:I

    .line 86
    add-int/lit8 p2, p2, -0x1

    .line 88
    sput p2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->y:I

    .line 90
    if-nez p2, :cond_3

    .line 92
    sget-object p2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->x:Ljava/util/concurrent/ScheduledExecutorService;

    .line 94
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    invoke-interface {p2}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 100
    sput-object v0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->x:Ljava/util/concurrent/ScheduledExecutorService;

    .line 102
    goto :goto_2

    .line 103
    :catchall_2
    move-exception p0

    .line 104
    goto :goto_3

    .line 105
    :cond_3
    :goto_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 106
    throw p0

    .line 107
    :goto_3
    :try_start_3
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 108
    throw p0
.end method

.method public static b(Landroidx/media3/common/util/b0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/b0;->k()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Landroidx/media3/exoplayer/audio/m0;

    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-virtual {p0, v1, v0}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 16
    :cond_0
    return-void
.end method

.method static synthetic f(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->A()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)Landroidx/media3/common/util/b0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->j:Landroidx/media3/common/util/b0;

    .line 3
    return-object p0
.end method

.method static synthetic x(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)Landroid/media/AudioTrack;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    return-object p0
.end method

.method private y(J)I
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {p1}, Landroid/media/AudioTrack;->getUnderrunCount()I

    .line 6
    move-result p1

    .line 7
    return p1
.end method


# virtual methods
.method public c(Landroidx/media3/common/l1;)V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroid/media/PlaybackParams;

    .line 3
    invoke-direct {v0}, Landroid/media/PlaybackParams;-><init>()V

    .line 6
    invoke-virtual {v0}, Landroid/media/PlaybackParams;->allowDefaults()Landroid/media/PlaybackParams;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p1, Landroidx/media3/common/l1;->a:F

    .line 12
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->c:F

    .line 14
    const v3, 0x3dcccccd    # 0.1f

    .line 17
    invoke-static {v1, v3, v2}, Landroidx/media3/common/util/r1;->w(FFF)F

    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/media/PlaybackParams;->setSpeed(F)Landroid/media/PlaybackParams;

    .line 24
    move-result-object v0

    .line 25
    iget p1, p1, Landroidx/media3/common/l1;->b:F

    .line 27
    const/high16 v1, 0x41000000    # 8.0f

    .line 29
    invoke-static {p1, v3, v1}, Landroidx/media3/common/util/r1;->w(FFF)F

    .line 32
    move-result p1

    .line 33
    invoke-virtual {v0, p1}, Landroid/media/PlaybackParams;->setPitch(F)Landroid/media/PlaybackParams;

    .line 36
    move-result-object p1

    .line 37
    const/4 v0, 0x2

    .line 38
    invoke-virtual {p1, v0}, Landroid/media/PlaybackParams;->setAudioFallbackMode(I)Landroid/media/PlaybackParams;

    .line 41
    move-result-object p1

    .line 42
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 44
    invoke-virtual {v0, p1}, Landroid/media/AudioTrack;->setPlaybackParams(Landroid/media/PlaybackParams;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception p1

    .line 49
    const-string v0, "AudioTrackAudioOutput"

    .line 51
    const-string v1, "Failed to set playback params"

    .line 53
    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 58
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 60
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Landroid/media/PlaybackParams;->getSpeed()F

    .line 67
    move-result v0

    .line 68
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/audio/f1;->p(F)V

    .line 71
    return-void
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/common/l1;

    .line 9
    invoke-virtual {v0}, Landroid/media/PlaybackParams;->getSpeed()F

    .line 12
    move-result v2

    .line 13
    invoke-virtual {v0}, Landroid/media/PlaybackParams;->getPitch()F

    .line 16
    move-result v0

    .line 17
    invoke-direct {v1, v2, v0}, Landroidx/media3/common/l1;-><init>(FF)V

    .line 20
    return-object v1
.end method

.method public e(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/analytics/j4;->a()Landroid/media/metrics/LogSessionId;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, Landroidx/media3/exoplayer/z3;->a()Landroid/media/metrics/LogSessionId;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/a4;->a(Landroid/media/metrics/LogSessionId;Ljava/lang/Object;)Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 24
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/audio/h0;->a(Landroid/media/AudioTrack;Landroid/media/metrics/LogSessionId;)V

    .line 27
    :cond_1
    :goto_0
    return-void
.end method

.method public flush()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->o:Ljava/nio/ByteBuffer;

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->p:I

    .line 7
    const-wide/16 v1, 0x0

    .line 9
    iput-wide v1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->l:J

    .line 11
    iput-wide v1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->m:J

    .line 13
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->k:Z

    .line 15
    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->q:I

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 19
    invoke-virtual {v0}, Landroid/media/AudioTrack;->flush()V

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 24
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/f1;->n()V

    .line 27
    return-void
.end method

.method public g(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 6
    return-void
.end method

.method public i(Landroid/media/AudioDeviceInfo;)V
    .locals 1
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/AudioTrack;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 6
    return-void
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/f1;->b()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public k(II)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 10
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/audio/j0;->a(Landroid/media/AudioTrack;II)V

    .line 13
    return-void
.end method

.method public l()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->A()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/audio/f1;->i(J)Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public n(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/AudioTrack;->attachAuxEffect(I)I

    .line 6
    return-void
.end method

.method public o()V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 10
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x3

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    :goto_0
    return-void

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 20
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/k0;->a(Landroid/media/AudioTrack;)V

    .line 23
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 25
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/f1;->a()V

    .line 28
    return-void
.end method

.method public p(Ljava/nio/ByteBuffer;IJ)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->q:I

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->b:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 11
    iget v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 13
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/audio/o1;->c0(ILjava/nio/ByteBuffer;)I

    .line 16
    move-result v0

    .line 17
    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->q:I

    .line 19
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->D()V

    .line 22
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 25
    move-result v0

    .line 26
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->b:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 28
    iget-boolean v1, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 30
    const/4 v2, 0x1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    const-wide/high16 v3, -0x8000000000000000L

    .line 35
    cmp-long v1, p3, v3

    .line 37
    if-nez v1, :cond_1

    .line 39
    iget-wide p3, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->n:J

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iput-wide p3, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->n:J

    .line 44
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 46
    invoke-direct {p0, v1, p1, p3, p4}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->F(Landroid/media/AudioTrack;Ljava/nio/ByteBuffer;J)I

    .line 49
    move-result p1

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 53
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 56
    move-result p4

    .line 57
    invoke-virtual {p3, p1, p4, v2}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 60
    move-result p1

    .line 61
    :goto_1
    if-gez p1, :cond_4

    .line 63
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->C(I)Z

    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_3

    .line 69
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->d:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;

    .line 71
    if-eqz p3, :cond_3

    .line 73
    invoke-interface {p3}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;->a()V

    .line 76
    :cond_3
    new-instance p3, Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;

    .line 78
    invoke-direct {p3, p1, p2}, Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;-><init>(IZ)V

    .line 81
    throw p3

    .line 82
    :cond_4
    if-ne p1, v0, :cond_5

    .line 84
    goto :goto_2

    .line 85
    :cond_5
    const/4 v2, 0x0

    .line 86
    :goto_2
    iget-boolean p3, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->g:Z

    .line 88
    if-eqz p3, :cond_6

    .line 90
    iget-wide p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->l:J

    .line 92
    int-to-long v0, p1

    .line 93
    add-long/2addr p2, v0

    .line 94
    iput-wide p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->l:J

    .line 96
    return v2

    .line 97
    :cond_6
    if-eqz v2, :cond_7

    .line 99
    iget-wide p3, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->m:J

    .line 101
    iget p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->q:I

    .line 103
    int-to-long v0, p1

    .line 104
    int-to-long p1, p2

    .line 105
    mul-long/2addr v0, p1

    .line 106
    add-long/2addr v0, p3

    .line 107
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->m:J

    .line 109
    :cond_7
    return v2
.end method

.method public pause()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/f1;->m()V

    .line 6
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->k:Z

    .line 8
    if-eqz v0, :cond_1

    .line 10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->v()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 20
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    .line 23
    return-void
.end method

.method public play()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/f1;->q()V

    .line 6
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->k:Z

    .line 8
    if-eqz v0, :cond_1

    .line 10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->v()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 20
    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    .line 23
    return-void
.end method

.method public q(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->j:Landroidx/media3/common/util/b0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->o(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->j:Landroidx/media3/common/util/b0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->c(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/f1;->h()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 11
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    .line 14
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    const/16 v1, 0x1d

    .line 18
    if-lt v0, v1, :cond_1

    .line 20
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->v()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->i:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;->a(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;)V

    .line 34
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->e:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;

    .line 36
    if-eqz v0, :cond_2

    .line 38
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->d(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;)V

    .line 41
    const/4 v0, 0x0

    .line 42
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->e:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;

    .line 44
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 46
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->j:Landroidx/media3/common/util/b0;

    .line 48
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->E(Landroid/media/AudioTrack;Landroidx/media3/common/util/b0;)V

    .line 51
    return-void
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getAudioSessionId()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public stop()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->k:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->k:Z

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f:Landroidx/media3/exoplayer/audio/f1;

    .line 11
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->A()J

    .line 14
    move-result-wide v1

    .line 15
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/audio/f1;->g(J)V

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 20
    invoke-virtual {v0}, Landroid/media/AudioTrack;->stop()V

    .line 23
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->p:I

    .line 26
    return-void
.end method

.method public t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0, p1}, Landroid/media/AudioTrack;->setAuxEffectSendLevel(F)I

    .line 6
    return-void
.end method

.method public v()Z
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 9
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/i0;->a(Landroid/media/AudioTrack;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public w()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getBufferSizeInFrames()I

    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    return-wide v0
.end method

.method public z()Landroid/media/AudioTrack;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a:Landroid/media/AudioTrack;

    .line 3
    return-object v0
.end method
