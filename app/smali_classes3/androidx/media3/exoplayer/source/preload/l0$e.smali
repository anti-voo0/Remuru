.class final Landroidx/media3/exoplayer/source/preload/l0$e;
.super Ljava/lang/Object;
.source "PreCacheHelper.java"

# interfaces
.implements Lcom/google/common/base/s0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/common/base/s0<",
        "Landroidx/media3/exoplayer/util/c;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Landroid/os/Handler;

.field private b:Landroidx/media3/exoplayer/source/preload/l0$b;

.field private c:I
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/os/Handler;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->a:Landroid/os/Handler;

    return-void
.end method

.method synthetic constructor <init>(Landroid/os/Handler;Landroidx/media3/exoplayer/source/preload/l0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/preload/l0$e;-><init>(Landroid/os/Handler;)V

    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/source/preload/l0$e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/l0$e;->f()V

    .line 4
    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/source/preload/l0$e;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l0$e;->h()Z

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->b:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 10
    if-eqz p0, :cond_0

    .line 12
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l0$b;->l()V

    .line 15
    :cond_0
    return-void
.end method

.method private f()V
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->c:I

    .line 4
    const/4 v1, 0x1

    .line 5
    if-lez v0, :cond_0

    .line 7
    move v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->c:I

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iput v0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->c:I

    .line 18
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l0$e;->h()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->a:Landroid/os/Handler;

    .line 26
    new-instance v1, Landroidx/media3/exoplayer/source/preload/t0;

    .line 28
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/t0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$e;)V

    .line 31
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    :goto_1
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw v0
.end method


# virtual methods
.method public e()Landroidx/media3/exoplayer/source/preload/l0$f;
    .locals 3

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->c:I

    .line 4
    add-int/lit8 v0, v0, 0x1

    .line 6
    iput v0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->c:I

    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    new-instance v0, Landroidx/media3/exoplayer/source/preload/l0$f;

    .line 11
    new-instance v1, Landroidx/media3/exoplayer/source/preload/u0;

    .line 13
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/u0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$e;)V

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/source/preload/l0$f;-><init>(Ljava/lang/Runnable;Landroidx/media3/exoplayer/source/preload/l0$a;)V

    .line 20
    return-object v0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

.method public g(Landroidx/media3/exoplayer/source/preload/l0$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->b:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 3
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l0$e;->e()Landroidx/media3/exoplayer/source/preload/l0$f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/l0$e;->c:I

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    monitor-exit p0

    .line 10
    return v0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw v0
.end method
