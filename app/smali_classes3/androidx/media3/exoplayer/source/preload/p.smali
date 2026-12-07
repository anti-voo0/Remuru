.class public final Landroidx/media3/exoplayer/source/preload/p;
.super Landroidx/media3/exoplayer/source/preload/l;
.source "DefaultPreloadManager.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/preload/p$b;,
        Landroidx/media3/exoplayer/source/preload/p$h;,
        Landroidx/media3/exoplayer/source/preload/p$e;,
        Landroidx/media3/exoplayer/source/preload/p$d;,
        Landroidx/media3/exoplayer/source/preload/p$f;,
        Landroidx/media3/exoplayer/source/preload/p$g;,
        Landroidx/media3/exoplayer/source/preload/p$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/source/preload/l<",
        "Ljava/lang/Integer;",
        "Landroidx/media3/exoplayer/source/preload/p$g;",
        ">;"
    }
.end annotation


# instance fields
.field private final l:Landroidx/media3/exoplayer/j5;

.field private final m:Landroidx/media3/exoplayer/trackselection/e0;

.field private final n:Landroidx/media3/exoplayer/d5;

.field private final o:Landroidx/media3/exoplayer/source/preload/c1$b;

.field private final p:Landroid/os/HandlerThread;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final q:Landroidx/media3/exoplayer/source/preload/l0$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final r:Landroidx/media3/common/util/x;

.field private s:Z


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/source/preload/p$b;)V
    .locals 12

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$h;

    invoke-direct {v0}, Landroidx/media3/exoplayer/source/preload/p$h;-><init>()V

    iget-object v1, p1, Landroidx/media3/exoplayer/source/preload/l$a;->a:Landroidx/media3/exoplayer/source/preload/h1;

    iget-object v2, p1, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 3
    invoke-interface {v2}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/exoplayer/source/s0$a;

    .line 4
    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/exoplayer/source/preload/l;-><init>(Landroidx/media3/exoplayer/source/preload/g1;Landroidx/media3/exoplayer/source/preload/h1;Landroidx/media3/exoplayer/source/s0$a;)V

    .line 5
    new-instance v0, Landroidx/media3/exoplayer/j$b;

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->j(Landroidx/media3/exoplayer/source/preload/p$b;)Lcom/google/common/base/s0;

    move-result-object v1

    invoke-interface {v1}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/m5;

    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/j$b;-><init>(Landroidx/media3/exoplayer/m5;)V

    .line 7
    invoke-virtual {v0}, Landroidx/media3/exoplayer/j$b;->d()Landroidx/media3/exoplayer/j;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/p;->l:Landroidx/media3/exoplayer/j5;

    .line 8
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->k(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/exoplayer/d5;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/p;->n:Landroidx/media3/exoplayer/d5;

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->m(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/exoplayer/trackselection/e0$a;

    move-result-object v2

    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->l(Landroidx/media3/exoplayer/source/preload/p$b;)Landroid/content/Context;

    move-result-object v3

    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/trackselection/e0$a;->a(Landroid/content/Context;)Landroidx/media3/exoplayer/trackselection/e0;

    move-result-object v7

    iput-object v7, p0, Landroidx/media3/exoplayer/source/preload/p;->m:Landroidx/media3/exoplayer/trackselection/e0;

    .line 10
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->n(Landroidx/media3/exoplayer/source/preload/p$b;)Lcom/google/common/base/s0;

    move-result-object v2

    invoke-interface {v2}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Landroidx/media3/exoplayer/upstream/d;

    .line 11
    new-instance v2, Landroidx/media3/exoplayer/source/preload/o;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v7, v2, v8}, Landroidx/media3/exoplayer/trackselection/e0;->e(Landroidx/media3/exoplayer/trackselection/e0$b;Landroidx/media3/exoplayer/upstream/d;)V

    .line 12
    invoke-virtual {v1}, Landroidx/media3/exoplayer/d5;->a()Landroid/os/Looper;

    move-result-object v11

    .line 13
    new-instance v4, Landroidx/media3/exoplayer/source/preload/c1$b;

    iget-object v1, p1, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 14
    invoke-interface {v1}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Landroidx/media3/exoplayer/source/s0$a;

    new-instance v6, Landroidx/media3/exoplayer/source/preload/p$e;

    const/4 v1, 0x0

    invoke-direct {v6, p0, v1}, Landroidx/media3/exoplayer/source/preload/p$e;-><init>(Landroidx/media3/exoplayer/source/preload/p;Landroidx/media3/exoplayer/source/preload/p$a;)V

    .line 15
    invoke-virtual {v0}, Landroidx/media3/exoplayer/j;->a()[Landroidx/media3/exoplayer/i5;

    move-result-object v9

    .line 16
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->p(Landroidx/media3/exoplayer/source/preload/p$b;)Lcom/google/common/base/s0;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Landroidx/media3/exoplayer/v3;

    invoke-direct/range {v4 .. v11}, Landroidx/media3/exoplayer/source/preload/c1$b;-><init>(Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/source/preload/c1$d;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/upstream/d;[Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/v3;Landroid/os/Looper;)V

    .line 17
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->o(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/common/util/k;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroidx/media3/exoplayer/source/preload/c1$b;->l(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/source/preload/c1$b;

    iput-object v4, p0, Landroidx/media3/exoplayer/source/preload/p;->o:Landroidx/media3/exoplayer/source/preload/c1$b;

    .line 18
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->g(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/datasource/cache/Cache;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 19
    new-instance v2, Landroid/os/HandlerThread;

    const-string v3, "DefaultPreloadManager:PreCacheHelper"

    invoke-direct {v2, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v2, p0, Landroidx/media3/exoplayer/source/preload/p;->p:Landroid/os/HandlerThread;

    .line 20
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 21
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->h(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/datasource/o$a;

    move-result-object v3

    if-eqz v3, :cond_0

    .line 22
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->h(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/datasource/o$a;

    move-result-object v3

    goto :goto_0

    .line 23
    :cond_0
    new-instance v3, Landroidx/media3/datasource/w$a;

    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->l(Landroidx/media3/exoplayer/source/preload/p$b;)Landroid/content/Context;

    move-result-object v4

    invoke-direct {v3, v4}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    .line 24
    :goto_0
    new-instance v4, Landroidx/media3/exoplayer/source/preload/l0$c;

    .line 25
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->l(Landroidx/media3/exoplayer/source/preload/p$b;)Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v4, v5, v0, v3, v2}, Landroidx/media3/exoplayer/source/preload/l0$c;-><init>(Landroid/content/Context;Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o$a;Landroid/os/Looper;)V

    .line 26
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->i(Landroidx/media3/exoplayer/source/preload/p$b;)Ljava/util/concurrent/Executor;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroidx/media3/exoplayer/source/preload/l0$c;->b(Ljava/util/concurrent/Executor;)Landroidx/media3/exoplayer/source/preload/l0$c;

    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$d;

    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/source/preload/p$d;-><init>(Landroidx/media3/exoplayer/source/preload/p;Landroidx/media3/exoplayer/source/preload/p$a;)V

    .line 27
    invoke-virtual {v4, v0}, Landroidx/media3/exoplayer/source/preload/l0$c;->c(Landroidx/media3/exoplayer/source/preload/l0$d;)Landroidx/media3/exoplayer/source/preload/l0$c;

    iput-object v4, p0, Landroidx/media3/exoplayer/source/preload/p;->q:Landroidx/media3/exoplayer/source/preload/l0$c;

    goto :goto_1

    .line 28
    :cond_1
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/p;->p:Landroid/os/HandlerThread;

    .line 29
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/p;->q:Landroidx/media3/exoplayer/source/preload/l0$c;

    .line 30
    :goto_1
    invoke-static {p1}, Landroidx/media3/exoplayer/source/preload/p$b;->o(Landroidx/media3/exoplayer/source/preload/p$b;)Landroidx/media3/common/util/k;

    move-result-object p1

    invoke-interface {p1, v11, v1}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p;->r:Landroidx/media3/common/util/x;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/p$b;Landroidx/media3/exoplayer/source/preload/p$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/preload/p;-><init>(Landroidx/media3/exoplayer/source/preload/p$b;)V

    return-void
.end method

.method public static synthetic V(Landroidx/media3/exoplayer/source/preload/p$g;)Z
    .locals 1

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 3
    const/high16 v0, -0x80000000

    .line 5
    if-ne p0, v0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static synthetic W()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic X(Landroidx/media3/exoplayer/source/preload/p;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p;->l:Landroidx/media3/exoplayer/j5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/j5;->release()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p;->m:Landroidx/media3/exoplayer/trackselection/e0;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/e0;->j()V

    .line 11
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p;->n:Landroidx/media3/exoplayer/d5;

    .line 13
    invoke-virtual {p0}, Landroidx/media3/exoplayer/d5;->b()V

    .line 16
    return-void
.end method

.method static synthetic Y(Landroidx/media3/exoplayer/source/preload/p;)Landroidx/media3/exoplayer/source/preload/c1$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/p;->o:Landroidx/media3/exoplayer/source/preload/c1$b;

    .line 3
    return-object p0
.end method

.method private static synthetic a0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private b0(Landroidx/media3/exoplayer/source/preload/c1;Landroidx/media3/exoplayer/source/preload/p$g;)V
    .locals 1

    .prologue
    .line 1
    iget p2, p2, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 3
    const/high16 v0, -0x80000000

    .line 5
    if-eq p2, v0, :cond_1

    .line 7
    const/4 v0, -0x1

    .line 8
    if-eq p2, v0, :cond_1

    .line 10
    if-nez p2, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void

    .line 14
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/c1;->j1()V

    .line 17
    return-void
.end method

.method private d0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p;->p:Landroid/os/HandlerThread;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 8
    :cond_0
    return-void
.end method

.method private e0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p;->r:Landroidx/media3/common/util/x;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/m;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/m;-><init>(Landroidx/media3/exoplayer/source/preload/p;)V

    .line 8
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method


# virtual methods
.method protected bridge synthetic I(Landroidx/media3/exoplayer/source/preload/l$b;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/p;->c0(Landroidx/media3/exoplayer/source/preload/l$b;Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 6
    return-void
.end method

.method protected K()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p;->s:Z

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/p;->e0()V

    .line 7
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/p;->d0()V

    .line 10
    return-void
.end method

.method protected L(Landroidx/media3/exoplayer/source/preload/l$b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/exoplayer/source/preload/p$g;",
            ">.b;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p;->s:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/l$b;->d()V

    .line 9
    instance-of v0, p1, Landroidx/media3/exoplayer/source/preload/p$f;

    .line 11
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 14
    check-cast p1, Landroidx/media3/exoplayer/source/preload/p$f;

    .line 16
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/preload/p$f;->f()Landroidx/media3/exoplayer/source/preload/c1;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/c1;->q1()V

    .line 23
    iget-object v0, p1, Landroidx/media3/exoplayer/source/preload/p$f;->f:Landroidx/media3/exoplayer/source/preload/l0;

    .line 25
    if-eqz v0, :cond_1

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/preload/l0;->l(Z)V

    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p1, Landroidx/media3/exoplayer/source/preload/p$f;->f:Landroidx/media3/exoplayer/source/preload/l0;

    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method protected Z(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Ljava/lang/Integer;)Landroidx/media3/exoplayer/source/preload/l$b;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/exoplayer/source/s0;",
            "Ljava/lang/Integer;",
            ")",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/exoplayer/source/preload/p$g;",
            ">.b;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/p;->o:Landroidx/media3/exoplayer/source/preload/c1$b;

    .line 5
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/preload/c1$b;->k(Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/source/preload/c1;

    .line 8
    move-result-object p2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/p;->o:Landroidx/media3/exoplayer/source/preload/c1$b;

    .line 12
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/source/preload/c1$b;->j(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/c1;

    .line 15
    move-result-object p2

    .line 16
    :goto_0
    new-instance v0, Landroidx/media3/exoplayer/source/preload/p$f;

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/preload/p$f;-><init>(Landroidx/media3/exoplayer/source/preload/p;Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/preload/c1;Ljava/lang/Integer;)V

    .line 21
    return-object v0
.end method

.method protected c0(Landroidx/media3/exoplayer/source/preload/l$b;Landroidx/media3/exoplayer/source/preload/p$g;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/exoplayer/source/preload/p$g;",
            ">.b;",
            "Landroidx/media3/exoplayer/source/preload/p$g;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/p;->s:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    instance-of v0, p1, Landroidx/media3/exoplayer/source/preload/p$f;

    .line 8
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$f;

    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/p$f;->f()Landroidx/media3/exoplayer/source/preload/c1;

    .line 17
    move-result-object v1

    .line 18
    invoke-direct {p0, v1, p2}, Landroidx/media3/exoplayer/source/preload/p;->b0(Landroidx/media3/exoplayer/source/preload/c1;Landroidx/media3/exoplayer/source/preload/p$g;)V

    .line 21
    sget-object v2, Landroidx/media3/exoplayer/source/preload/p$g;->i:Landroidx/media3/exoplayer/source/preload/p$g;

    .line 23
    invoke-virtual {p2, v2}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    new-instance p1, Landroidx/media3/exoplayer/source/preload/n;

    .line 31
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 34
    invoke-virtual {p0, v1, p1}, Landroidx/media3/exoplayer/source/preload/l;->G(Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 37
    return-void

    .line 38
    :cond_1
    iget v2, p2, Landroidx/media3/exoplayer/source/preload/p$g;->a:I

    .line 40
    const/4 v3, -0x1

    .line 41
    if-ne v2, v3, :cond_3

    .line 43
    iget-object v1, v0, Landroidx/media3/exoplayer/source/preload/p$f;->f:Landroidx/media3/exoplayer/source/preload/l0;

    .line 45
    if-nez v1, :cond_2

    .line 47
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/p;->q:Landroidx/media3/exoplayer/source/preload/l0$c;

    .line 49
    const-string v2, "DefaultPreloadManager wasn\'t configured with a Cache"

    .line 51
    invoke-static {v1, v2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    iget-object p1, p1, Landroidx/media3/exoplayer/source/preload/l$b;->a:Landroidx/media3/common/z0;

    .line 56
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/preload/l0$c;->a(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/l0;

    .line 59
    move-result-object p1

    .line 60
    iput-object p1, v0, Landroidx/media3/exoplayer/source/preload/p$f;->f:Landroidx/media3/exoplayer/source/preload/l0;

    .line 62
    :cond_2
    iget-object p1, v0, Landroidx/media3/exoplayer/source/preload/p$f;->f:Landroidx/media3/exoplayer/source/preload/l0;

    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    iget-wide v0, p2, Landroidx/media3/exoplayer/source/preload/p$g;->b:J

    .line 69
    iget-wide v2, p2, Landroidx/media3/exoplayer/source/preload/p$g;->c:J

    .line 71
    invoke-virtual {p1, v0, v1, v2, v3}, Landroidx/media3/exoplayer/source/preload/l0;->k(JJ)V

    .line 74
    return-void

    .line 75
    :cond_3
    iget-wide p1, p2, Landroidx/media3/exoplayer/source/preload/p$g;->b:J

    .line 77
    invoke-static {p1, p2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 80
    move-result-wide p1

    .line 81
    invoke-virtual {v1, p1, p2}, Landroidx/media3/exoplayer/source/preload/c1;->p1(J)V

    .line 84
    return-void
.end method

.method public f0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l;->b:Landroidx/media3/exoplayer/source/preload/g1;

    .line 3
    check-cast v0, Landroidx/media3/exoplayer/source/preload/p$h;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/preload/p$h;->d(I)V

    .line 8
    return-void
.end method

.method protected bridge synthetic q(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Ljava/lang/Object;)Landroidx/media3/exoplayer/source/preload/l$b;
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/source/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p3, Ljava/lang/Integer;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/preload/p;->Z(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Ljava/lang/Integer;)Landroidx/media3/exoplayer/source/preload/l$b;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
