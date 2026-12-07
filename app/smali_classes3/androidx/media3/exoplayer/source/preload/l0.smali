.class public final Landroidx/media3/exoplayer/source/preload/l0;
.super Ljava/lang/Object;
.source "PreCacheHelper.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/preload/l0$d;,
        Landroidx/media3/exoplayer/source/preload/l0$b;,
        Landroidx/media3/exoplayer/source/preload/l0$g;,
        Landroidx/media3/exoplayer/source/preload/l0$e;,
        Landroidx/media3/exoplayer/source/preload/l0$f;,
        Landroidx/media3/exoplayer/source/preload/l0$c;
    }
.end annotation


# static fields
.field static final i:I = 0x5
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/media3/common/z0;

.field private final b:Landroidx/media3/exoplayer/source/s0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final c:Landroidx/media3/exoplayer/offline/DownloadHelper$d;

.field private final d:Landroidx/media3/exoplayer/offline/v;

.field private final e:Landroidx/media3/exoplayer/source/preload/l0$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final f:Landroid/os/Handler;

.field private final g:Landroid/os/Handler;

.field private h:Landroidx/media3/exoplayer/source/preload/l0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/offline/DownloadHelper$d;Landroidx/media3/exoplayer/offline/v;Landroid/os/Looper;Landroidx/media3/exoplayer/source/preload/l0$d;)V
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/source/s0$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/exoplayer/source/preload/l0$d;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0;->a:Landroidx/media3/common/z0;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0;->b:Landroidx/media3/exoplayer/source/s0$a;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l0;->c:Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/l0;->d:Landroidx/media3/exoplayer/offline/v;

    .line 12
    iput-object p6, p0, Landroidx/media3/exoplayer/source/preload/l0;->e:Landroidx/media3/exoplayer/source/preload/l0$d;

    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-static {p5, p1}, Landroidx/media3/common/util/r1;->I(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 18
    move-result-object p2

    .line 19
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l0;->f:Landroid/os/Handler;

    .line 21
    invoke-static {p1}, Landroidx/media3/common/util/r1;->M(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l0;->g:Landroid/os/Handler;

    .line 27
    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/source/preload/l0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->h:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/preload/l0$b;->j(Z)V

    .line 9
    :cond_0
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/source/preload/l0;JJ)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0;->h:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/preload/l0$b;->k(JJ)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0;->h:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/preload/l0$b;->j(Z)V

    .line 20
    :cond_1
    new-instance v2, Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 22
    move-object v3, p0

    .line 23
    move-wide v4, p1

    .line 24
    move-wide v6, p3

    .line 25
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/source/preload/l0$b;-><init>(Landroidx/media3/exoplayer/source/preload/l0;JJ)V

    .line 28
    iput-object v2, v3, Landroidx/media3/exoplayer/source/preload/l0;->h:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 30
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/source/preload/l0;Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0;->h:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/l0$b;->j(Z)V

    .line 9
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/l0;->h:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 11
    :cond_0
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->f:Landroid/os/Handler;

    .line 13
    invoke-virtual {p0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 16
    return-void
.end method

.method static synthetic d(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->f:Landroid/os/Handler;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/source/preload/l0$d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->e:Landroidx/media3/exoplayer/source/preload/l0$d;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->b:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/common/z0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->a:Landroidx/media3/common/z0;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/offline/DownloadHelper$d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->c:Landroidx/media3/exoplayer/offline/DownloadHelper$d;

    .line 3
    return-object p0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/source/preload/l0;)Landroidx/media3/exoplayer/offline/v;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->d:Landroidx/media3/exoplayer/offline/v;

    .line 3
    return-object p0
.end method

.method static synthetic j(Landroidx/media3/exoplayer/source/preload/l0;)Landroid/os/Handler;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/l0;->g:Landroid/os/Handler;

    .line 3
    return-object p0
.end method


# virtual methods
.method public k(JJ)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0;->f:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/j0;

    .line 5
    move-object v2, p0

    .line 6
    move-wide v3, p1

    .line 7
    move-wide v5, p3

    .line 8
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/preload/j0;-><init>(Landroidx/media3/exoplayer/source/preload/l0;JJ)V

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    return-void
.end method

.method public l(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0;->f:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/k0;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/k0;-><init>(Landroidx/media3/exoplayer/source/preload/l0;Z)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method public m()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l0;->f:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/i0;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/i0;-><init>(Landroidx/media3/exoplayer/source/preload/l0;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method
