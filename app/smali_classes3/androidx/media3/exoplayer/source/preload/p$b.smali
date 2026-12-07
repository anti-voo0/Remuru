.class public final Landroidx/media3/exoplayer/source/preload/p$b;
.super Landroidx/media3/exoplayer/source/preload/l$a;
.source "DefaultPreloadManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/source/preload/l$a<",
        "Ljava/lang/Integer;",
        "Landroidx/media3/exoplayer/source/preload/p$g;",
        ">;"
    }
.end annotation


# instance fields
.field private final d:Landroid/content/Context;

.field private e:Landroidx/media3/datasource/o$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Landroidx/media3/exoplayer/d5;

.field private g:Landroidx/media3/exoplayer/trackselection/e0$a;

.field private h:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/upstream/d;",
            ">;"
        }
    .end annotation
.end field

.field private i:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/m5;",
            ">;"
        }
    .end annotation
.end field

.field private j:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/v3;",
            ">;"
        }
    .end annotation
.end field

.field private k:Landroidx/media3/datasource/cache/Cache;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Ljava/util/concurrent/Executor;

.field private m:Landroidx/media3/common/util/k;

.field private n:Z

.field private o:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/source/preload/h1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/exoplayer/source/preload/h1<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/exoplayer/source/preload/p$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$h;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/source/preload/p$h;-><init>()V

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/source/preload/p$c;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p1, v2}, Landroidx/media3/exoplayer/source/preload/p$c;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/source/preload/p$a;)V

    .line 12
    invoke-direct {p0, v0, p2, v1}, Landroidx/media3/exoplayer/source/preload/l$a;-><init>(Landroidx/media3/exoplayer/source/preload/g1;Landroidx/media3/exoplayer/source/preload/h1;Landroidx/media3/exoplayer/source/preload/h0;)V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->d:Landroid/content/Context;

    .line 17
    new-instance p2, Landroidx/media3/exoplayer/d5;

    .line 19
    invoke-direct {p2, v2}, Landroidx/media3/exoplayer/d5;-><init>(Landroid/os/Looper;)V

    .line 22
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$b;->f:Landroidx/media3/exoplayer/d5;

    .line 24
    new-instance p2, Landroidx/media3/exoplayer/source/preload/t;

    .line 26
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 29
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$b;->g:Landroidx/media3/exoplayer/trackselection/e0$a;

    .line 31
    new-instance p2, Landroidx/media3/exoplayer/source/preload/u;

    .line 33
    invoke-direct {p2, p1}, Landroidx/media3/exoplayer/source/preload/u;-><init>(Landroid/content/Context;)V

    .line 36
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/p$b;->h:Lcom/google/common/base/s0;

    .line 38
    new-instance p2, Landroidx/media3/exoplayer/source/preload/v;

    .line 40
    invoke-direct {p2, p1}, Landroidx/media3/exoplayer/source/preload/v;-><init>(Landroid/content/Context;)V

    .line 43
    invoke-static {p2}, Lcom/google/common/base/t0;->b(Lcom/google/common/base/s0;)Lcom/google/common/base/s0;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->i:Lcom/google/common/base/s0;

    .line 49
    new-instance p1, Landroidx/media3/exoplayer/e1;

    .line 51
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 54
    invoke-static {p1}, Lcom/google/common/base/t0;->b(Lcom/google/common/base/s0;)Lcom/google/common/base/s0;

    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->j:Lcom/google/common/base/s0;

    .line 60
    new-instance p1, Landroidx/media3/exoplayer/dash/offline/b;

    .line 62
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 65
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->l:Ljava/util/concurrent/Executor;

    .line 67
    sget-object p1, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 69
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->m:Landroidx/media3/common/util/k;

    .line 71
    return-void
.end method

.method public static synthetic b(Landroid/content/Context;)Landroidx/media3/exoplayer/upstream/d;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/upstream/k;->o(Landroid/content/Context;)Landroidx/media3/exoplayer/upstream/k;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/upstream/d;)Landroidx/media3/exoplayer/upstream/d;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/v3;)Landroidx/media3/exoplayer/v3;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static synthetic e(Landroid/content/Context;)Landroidx/media3/exoplayer/m5;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/m;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/m;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/m5;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/datasource/cache/Cache;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->k:Landroidx/media3/datasource/cache/Cache;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/datasource/o$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->e:Landroidx/media3/datasource/o$a;

    .line 3
    return-object p0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/source/preload/p$b;)Ljava/util/concurrent/Executor;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->l:Ljava/util/concurrent/Executor;

    .line 3
    return-object p0
.end method

.method static synthetic j(Landroidx/media3/exoplayer/source/preload/p$b;)Lcom/google/common/base/s0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->i:Lcom/google/common/base/s0;

    .line 3
    return-object p0
.end method

.method static synthetic k(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/exoplayer/d5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->f:Landroidx/media3/exoplayer/d5;

    .line 3
    return-object p0
.end method

.method static synthetic l(Landroidx/media3/exoplayer/source/preload/p$b;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->d:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method static synthetic m(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/exoplayer/trackselection/e0$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->g:Landroidx/media3/exoplayer/trackselection/e0$a;

    .line 3
    return-object p0
.end method

.method static synthetic n(Landroidx/media3/exoplayer/source/preload/p$b;)Lcom/google/common/base/s0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->h:Lcom/google/common/base/s0;

    .line 3
    return-object p0
.end method

.method static synthetic o(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/common/util/k;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->m:Landroidx/media3/common/util/k;

    .line 3
    return-object p0
.end method

.method static synthetic p(Landroidx/media3/exoplayer/source/preload/p$b;)Lcom/google/common/base/s0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->j:Lcom/google/common/base/s0;

    .line 3
    return-object p0
.end method


# virtual methods
.method public A(Landroidx/media3/exoplayer/source/preload/h0;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->k:Landroidx/media3/datasource/cache/Cache;

    .line 17
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/preload/h0;->b(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/exoplayer/source/preload/h0;

    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->e:Landroidx/media3/datasource/o$a;

    .line 23
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/preload/h0;->a(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/preload/h0;

    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 29
    return-object p0
.end method

.method public B(Landroid/os/Looper;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    move-result-object v0

    .line 13
    if-eq p1, v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 21
    new-instance v0, Landroidx/media3/exoplayer/d5;

    .line 23
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/d5;-><init>(Landroid/os/Looper;)V

    .line 26
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->f:Landroidx/media3/exoplayer/d5;

    .line 28
    return-object p0
.end method

.method public C(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    new-instance v0, Landroidx/media3/exoplayer/source/preload/r;

    .line 17
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/preload/r;-><init>(Landroidx/media3/exoplayer/m5;)V

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->i:Lcom/google/common/base/s0;

    .line 22
    return-object p0
.end method

.method public D(Landroidx/media3/exoplayer/trackselection/e0$a;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->g:Landroidx/media3/exoplayer/trackselection/e0$a;

    .line 17
    return-object p0
.end method

.method public bridge synthetic a()Landroidx/media3/exoplayer/source/preload/l;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/p$b;->q()Landroidx/media3/exoplayer/source/preload/p;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q()Landroidx/media3/exoplayer/source/preload/p;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 10
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p;

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/source/preload/p;-><init>(Landroidx/media3/exoplayer/source/preload/p$b;Landroidx/media3/exoplayer/source/preload/p$a;)V

    .line 16
    return-object v0
.end method

.method public r()Landroidx/media3/exoplayer/ExoPlayer;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->d:Landroid/content/Context;

    .line 5
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;)V

    .line 8
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/preload/p$b;->s(Landroidx/media3/exoplayer/ExoPlayer$b;)Landroidx/media3/exoplayer/ExoPlayer;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public s(Landroidx/media3/exoplayer/ExoPlayer$b;)Landroidx/media3/exoplayer/ExoPlayer;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 6
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/media3/exoplayer/source/s0$a;

    .line 12
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->N(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->h:Lcom/google/common/base/s0;

    .line 17
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/media3/exoplayer/upstream/d;

    .line 23
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->E(Landroidx/media3/exoplayer/upstream/d;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 26
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->i:Lcom/google/common/base/s0;

    .line 28
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroidx/media3/exoplayer/m5;

    .line 34
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->V(Landroidx/media3/exoplayer/m5;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 37
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->j:Lcom/google/common/base/s0;

    .line 39
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroidx/media3/exoplayer/v3;

    .line 45
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->K(Landroidx/media3/exoplayer/v3;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 48
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->f:Landroidx/media3/exoplayer/d5;

    .line 50
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->R(Landroidx/media3/exoplayer/d5;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 53
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->g:Landroidx/media3/exoplayer/trackselection/e0$a;

    .line 55
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->d:Landroid/content/Context;

    .line 57
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/trackselection/e0$a;->a(Landroid/content/Context;)Landroidx/media3/exoplayer/trackselection/e0;

    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->h0(Landroidx/media3/exoplayer/trackselection/e0;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 64
    invoke-virtual {p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->w()Landroidx/media3/exoplayer/ExoPlayer;

    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method

.method public t(Landroidx/media3/exoplayer/upstream/d;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    new-instance v0, Landroidx/media3/exoplayer/source/preload/s;

    .line 17
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/preload/s;-><init>(Landroidx/media3/exoplayer/upstream/d;)V

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->h:Lcom/google/common/base/s0;

    .line 22
    return-object p0
.end method

.method public u(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .param p1    # Landroidx/media3/datasource/cache/Cache;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->k:Landroidx/media3/datasource/cache/Cache;

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 19
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/preload/h0;->b(Landroidx/media3/datasource/cache/Cache;)Landroidx/media3/exoplayer/source/preload/h0;

    .line 22
    return-object p0
.end method

.method public v(Ljava/util/concurrent/Executor;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->l:Ljava/util/concurrent/Executor;

    .line 17
    return-object p0
.end method

.method public w(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->m:Landroidx/media3/common/util/k;

    .line 3
    return-object p0
.end method

.method public x(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$b;->e:Landroidx/media3/datasource/o$a;

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 19
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/preload/h0;->a(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/preload/h0;

    .line 22
    return-object p0
.end method

.method public y(Landroidx/media3/exoplayer/v3;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    new-instance v0, Landroidx/media3/exoplayer/source/preload/q;

    .line 17
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/preload/q;-><init>(Landroidx/media3/exoplayer/v3;)V

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->j:Lcom/google/common/base/s0;

    .line 22
    return-object p0
.end method

.method public z(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/source/preload/p$b;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p$b;->o:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 15
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$b$a;

    .line 17
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/source/preload/p$b$a;-><init>(Landroidx/media3/exoplayer/source/preload/p$b;Landroidx/media3/exoplayer/source/s0$a;)V

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 22
    return-object p0
.end method
