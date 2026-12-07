.class final Landroidx/media3/exoplayer/source/preload/l0$b;
.super Ljava/lang/Object;
.source "PreCacheHelper.java"

# interfaces
.implements Landroidx/media3/exoplayer/offline/DownloadHelper$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:J

.field private final c:J

.field private final d:Landroidx/media3/exoplayer/source/preload/l0$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final e:Landroidx/media3/exoplayer/offline/DownloadHelper;

.field private f:Z

.field private g:Landroidx/media3/exoplayer/offline/DownloadRequest;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Landroidx/media3/exoplayer/offline/u;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Landroidx/media3/exoplayer/source/preload/l0$g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Z
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field final synthetic k:Landroidx/media3/exoplayer/source/preload/l0;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/preload/l0;JJ)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 21
    move v0, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 27
    new-instance v0, Ljava/lang/Object;

    .line 29
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->a:Ljava/lang/Object;

    .line 34
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->b:J

    .line 36
    iput-wide p4, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->c:J

    .line 38
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->f(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/source/s0$a;

    .line 41
    move-result-object p2

    .line 42
    const/4 p3, 0x0

    .line 43
    if-eqz p2, :cond_1

    .line 45
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->d:Landroidx/media3/exoplayer/source/preload/l0$e;

    .line 47
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->h(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 50
    move-result-object p2

    .line 51
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->f(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/source/s0$a;

    .line 54
    move-result-object p3

    .line 55
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;

    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p3, p1}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->b(Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    new-instance p2, Landroidx/media3/exoplayer/source/preload/l0$e;

    .line 72
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 75
    move-result-object p4

    .line 76
    invoke-direct {p2, p4, p3}, Landroidx/media3/exoplayer/source/preload/l0$e;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/source/preload/l0$a;)V

    .line 79
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->d:Landroidx/media3/exoplayer/source/preload/l0$e;

    .line 81
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->h(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 84
    move-result-object p3

    .line 85
    invoke-virtual {p3, p2}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->f(Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 88
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->h(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 91
    move-result-object p3

    .line 92
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0;->g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;

    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p3, p1}, Landroidx/media3/exoplayer/offline/DownloadHelper$d;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 99
    move-result-object p1

    .line 100
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 102
    invoke-virtual {p2, p0}, Landroidx/media3/exoplayer/source/preload/l0$e;->g(Landroidx/media3/exoplayer/source/preload/l0$b;)V

    .line 105
    :goto_1
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->f:Z

    .line 107
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 109
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->Y(Landroidx/media3/exoplayer/offline/DownloadHelper$b;)V

    .line 112
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/preload/l0$d;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/l0;->g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p2, p0, p1}, Landroidx/media3/exoplayer/source/preload/l0$d;->d(Landroidx/media3/common/z0;Landroidx/media3/common/z0;)V

    .line 10
    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/common/util/r;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->j:Z

    .line 6
    if-eqz v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 14
    invoke-static {v1}, Landroidx/media3/exoplayer/source/preload/l0;->e(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/source/preload/l0$d;

    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 22
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/l0;->e(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/source/preload/l0$d;

    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p1, p0}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 29
    :cond_1
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p0
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/source/preload/l0$b;Ljava/io/IOException;Landroidx/media3/exoplayer/source/preload/l0$d;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/l0;->g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p2, p0, p1}, Landroidx/media3/exoplayer/source/preload/l0$d;->c(Landroidx/media3/common/z0;Ljava/io/IOException;)V

    .line 10
    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/source/preload/r0;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/source/preload/r0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$g;)V

    .line 11
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/preload/l0$b;->m(Landroidx/media3/common/util/r;)V

    .line 14
    return-void
.end method

.method public static synthetic g(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$g;Landroidx/media3/exoplayer/source/preload/l0$d;)V
    .locals 7

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/l0;->g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0$g;->b(Landroidx/media3/exoplayer/source/preload/l0$g;)J

    .line 10
    move-result-wide v2

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0$g;->c(Landroidx/media3/exoplayer/source/preload/l0$g;)J

    .line 14
    move-result-wide v4

    .line 15
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0$g;->d(Landroidx/media3/exoplayer/source/preload/l0$g;)F

    .line 18
    move-result v6

    .line 19
    move-object v0, p2

    .line 20
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/source/preload/l0$d;->a(Landroidx/media3/common/z0;JJF)V

    .line 23
    return-void
.end method

.method public static synthetic h(Landroidx/media3/exoplayer/source/preload/l0$b;Ljava/io/IOException;Landroidx/media3/exoplayer/source/preload/l0$d;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/source/preload/l0;->g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p2, p0, p1}, Landroidx/media3/exoplayer/source/preload/l0$d;->b(Landroidx/media3/common/z0;Ljava/io/IOException;)V

    .line 10
    return-void
.end method

.method public static synthetic i(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0$g;->e(Landroidx/media3/exoplayer/source/preload/l0$g;)Ljava/io/IOException;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0$g;->f(Landroidx/media3/exoplayer/source/preload/l0$g;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 19
    if-eqz v0, :cond_1

    .line 21
    new-instance p1, Landroidx/media3/exoplayer/source/preload/m0;

    .line 23
    invoke-direct {p1, p0, v0}, Landroidx/media3/exoplayer/source/preload/m0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$b;Ljava/io/IOException;)V

    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/preload/l0$b;->m(Landroidx/media3/common/util/r;)V

    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method private m(Landroidx/media3/common/util/r;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/r<",
            "Landroidx/media3/exoplayer/source/preload/l0$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/l0;->j(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/source/preload/o0;

    .line 9
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/o0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/common/util/r;)V

    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/offline/DownloadHelper;Z)V
    .locals 9

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-ne p2, v0, :cond_0

    .line 19
    move p2, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p2, v2

    .line 22
    :goto_0
    invoke-static {p2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 25
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 27
    if-ne p1, p2, :cond_1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v1, v2

    .line 31
    :goto_1
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 34
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->f:Z

    .line 36
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->b:J

    .line 38
    iget-wide v7, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->c:J

    .line 40
    const/4 v4, 0x0

    .line 41
    move-object v3, p1

    .line 42
    invoke-virtual/range {v3 .. v8}, Landroidx/media3/exoplayer/offline/DownloadHelper;->I([BJJ)Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 45
    move-result-object p1

    .line 46
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 48
    invoke-virtual {p2}, Landroidx/media3/exoplayer/offline/DownloadHelper;->Z()V

    .line 51
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 53
    invoke-static {p2}, Landroidx/media3/exoplayer/source/preload/l0;->g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;

    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Landroidx/media3/common/z0;->a()Landroidx/media3/common/z0$c;

    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/offline/DownloadRequest;->e(Landroidx/media3/common/z0$c;)Landroidx/media3/common/z0;

    .line 64
    move-result-object p2

    .line 65
    new-instance v0, Landroidx/media3/exoplayer/source/preload/n0;

    .line 67
    invoke-direct {v0, p0, p2}, Landroidx/media3/exoplayer/source/preload/n0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/common/z0;)V

    .line 70
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/preload/l0$b;->m(Landroidx/media3/common/util/r;)V

    .line 73
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->g:Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 75
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->d:Landroidx/media3/exoplayer/source/preload/l0$e;

    .line 77
    if-eqz p1, :cond_3

    .line 79
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/l0$e;->h()Z

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_2

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    return-void

    .line 87
    :cond_3
    :goto_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/l0$b;->l()V

    .line 90
    return-void
.end method

.method public b(Landroidx/media3/exoplayer/offline/DownloadHelper;Ljava/io/IOException;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 7
    invoke-static {v1}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    move v0, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v3

    .line 22
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 27
    if-ne p1, v0, :cond_1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v2, v3

    .line 31
    :goto_1
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 34
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->f:Z

    .line 36
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 38
    invoke-virtual {p1}, Landroidx/media3/exoplayer/offline/DownloadHelper;->Z()V

    .line 41
    new-instance p1, Landroidx/media3/exoplayer/source/preload/q0;

    .line 43
    invoke-direct {p1, p0, p2}, Landroidx/media3/exoplayer/source/preload/q0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$b;Ljava/io/IOException;)V

    .line 46
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/preload/l0$b;->m(Landroidx/media3/common/util/r;)V

    .line 49
    return-void
.end method

.method public j(Z)V
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 7
    invoke-static {v1}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    move v0, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 24
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->a:Ljava/lang/Object;

    .line 26
    monitor-enter v1

    .line 27
    :try_start_0
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->j:Z

    .line 29
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->g:Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->e:Landroidx/media3/exoplayer/offline/DownloadHelper;

    .line 35
    invoke-virtual {v0}, Landroidx/media3/exoplayer/offline/DownloadHelper;->Z()V

    .line 38
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 40
    if-eqz v0, :cond_2

    .line 42
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/l0$g;->f(Landroidx/media3/exoplayer/source/preload/l0$g;)Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 48
    :cond_1
    move-object v4, p0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 52
    if-eqz v0, :cond_3

    .line 54
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/l0$g;->g()V

    .line 57
    :cond_3
    if-eqz p1, :cond_1

    .line 59
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->h:Landroidx/media3/exoplayer/offline/u;

    .line 61
    if-eqz p1, :cond_1

    .line 63
    new-instance v0, Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 65
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->h:Landroidx/media3/exoplayer/offline/u;

    .line 67
    const/4 v3, 0x5

    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v2, 0x1

    .line 70
    move-object v4, p0

    .line 71
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/preload/l0$g;-><init>(Landroidx/media3/exoplayer/offline/u;ZILandroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$a;)V

    .line 74
    iput-object v0, v4, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 76
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 79
    :goto_1
    return-void

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    move-object v4, p0

    .line 82
    :goto_2
    move-object p1, v0

    .line 83
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    throw p1

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    goto :goto_2
.end method

.method public k(JJ)Z
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 7
    invoke-static {v1}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    move v0, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v2

    .line 22
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->a:Ljava/lang/Object;

    .line 27
    monitor-enter v0

    .line 28
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->j:Z

    .line 30
    if-nez v1, :cond_2

    .line 32
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->b:J

    .line 34
    cmp-long p1, p1, v4

    .line 36
    if-nez p1, :cond_2

    .line 38
    iget-wide p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->c:J

    .line 40
    cmp-long p1, p3, p1

    .line 42
    if-nez p1, :cond_2

    .line 44
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->f:Z

    .line 46
    if-nez p1, :cond_1

    .line 48
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 50
    if-eqz p1, :cond_2

    .line 52
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/l0$g;->f(Landroidx/media3/exoplayer/source/preload/l0$g;)Z

    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_2

    .line 58
    goto :goto_1

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    goto :goto_2

    .line 61
    :cond_1
    :goto_1
    move v2, v3

    .line 62
    :cond_2
    monitor-exit v0

    .line 63
    return v2

    .line 64
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    throw p1
.end method

.method public l()V
    .locals 7

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 7
    invoke-static {v1}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 14
    move-result-object v1

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 23
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->g:Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 25
    if-eqz v0, :cond_1

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 29
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/l0;->i(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/offline/v;

    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->g:Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 35
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/offline/v;->a(Landroidx/media3/exoplayer/offline/DownloadRequest;)Landroidx/media3/exoplayer/offline/u;

    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->h:Landroidx/media3/exoplayer/offline/u;

    .line 41
    new-instance v1, Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 43
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->h:Landroidx/media3/exoplayer/offline/u;

    .line 45
    const/4 v6, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x5

    .line 48
    move-object v5, p0

    .line 49
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/preload/l0$g;-><init>(Landroidx/media3/exoplayer/offline/u;ZILandroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$a;)V

    .line 52
    iput-object v1, v5, Landroidx/media3/exoplayer/source/preload/l0$b;->i:Landroidx/media3/exoplayer/source/preload/l0$g;

    .line 54
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 57
    const/4 v0, 0x0

    .line 58
    iput-object v0, v5, Landroidx/media3/exoplayer/source/preload/l0$b;->g:Landroidx/media3/exoplayer/offline/DownloadRequest;

    .line 60
    return-void

    .line 61
    :cond_1
    move-object v5, p0

    .line 62
    return-void
.end method

.method public n(Landroidx/media3/exoplayer/source/preload/l0$g;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/source/preload/p0;

    .line 9
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/p0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$g;)V

    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/source/preload/l0$g;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0$b;->k:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/l0;->d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/source/preload/s0;

    .line 9
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/s0;-><init>(Landroidx/media3/exoplayer/source/preload/l0$b;Landroidx/media3/exoplayer/source/preload/l0$g;)V

    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    return-void
.end method
