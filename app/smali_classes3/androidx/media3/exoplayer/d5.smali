.class public final Landroidx/media3/exoplayer/d5;
.super Ljava/lang/Object;
.source "PlaybackLooperProvider.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private b:Landroid/os/Looper;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Landroid/os/HandlerThread;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:I
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/d5;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Looper;)V
    .locals 1
    .param p1    # Landroid/os/Looper;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/d5;->a:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/d5;->b:Landroid/os/Looper;

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/d5;->c:Landroid/os/HandlerThread;

    const/4 p1, 0x0

    .line 6
    iput p1, p0, Landroidx/media3/exoplayer/d5;->d:I

    return-void
.end method


# virtual methods
.method public a()Landroid/os/Looper;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d5;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/d5;->b:Landroid/os/Looper;

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v1, :cond_1

    .line 9
    iget v1, p0, Landroidx/media3/exoplayer/d5;->d:I

    .line 11
    if-nez v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/d5;->c:Landroid/os/HandlerThread;

    .line 15
    if-nez v1, :cond_0

    .line 17
    move v1, v2

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 25
    new-instance v1, Landroid/os/HandlerThread;

    .line 27
    const-string v3, "ExoPlayer:Playback"

    .line 29
    const/16 v4, -0x10

    .line 31
    invoke-direct {v1, v3, v4}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 34
    iput-object v1, p0, Landroidx/media3/exoplayer/d5;->c:Landroid/os/HandlerThread;

    .line 36
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 39
    iget-object v1, p0, Landroidx/media3/exoplayer/d5;->c:Landroid/os/HandlerThread;

    .line 41
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 44
    move-result-object v1

    .line 45
    iput-object v1, p0, Landroidx/media3/exoplayer/d5;->b:Landroid/os/Looper;

    .line 47
    :cond_1
    iget v1, p0, Landroidx/media3/exoplayer/d5;->d:I

    .line 49
    add-int/2addr v1, v2

    .line 50
    iput v1, p0, Landroidx/media3/exoplayer/d5;->d:I

    .line 52
    iget-object v1, p0, Landroidx/media3/exoplayer/d5;->b:Landroid/os/Looper;

    .line 54
    monitor-exit v0

    .line 55
    return-object v1

    .line 56
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw v1
.end method

.method public b()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d5;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Landroidx/media3/exoplayer/d5;->d:I

    .line 6
    const/4 v2, 0x1

    .line 7
    if-lez v1, :cond_0

    .line 9
    move v1, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    iget v1, p0, Landroidx/media3/exoplayer/d5;->d:I

    .line 17
    sub-int/2addr v1, v2

    .line 18
    iput v1, p0, Landroidx/media3/exoplayer/d5;->d:I

    .line 20
    if-nez v1, :cond_1

    .line 22
    iget-object v1, p0, Landroidx/media3/exoplayer/d5;->c:Landroid/os/HandlerThread;

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-virtual {v1}, Landroid/os/HandlerThread;->quit()Z

    .line 29
    const/4 v1, 0x0

    .line 30
    iput-object v1, p0, Landroidx/media3/exoplayer/d5;->c:Landroid/os/HandlerThread;

    .line 32
    iput-object v1, p0, Landroidx/media3/exoplayer/d5;->b:Landroid/os/Looper;

    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    :goto_1
    monitor-exit v0

    .line 38
    return-void

    .line 39
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw v1
.end method
