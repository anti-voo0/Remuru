.class public final Landroidx/media3/exoplayer/audio/f0$a;
.super Ljava/lang/Object;
.source "AudioRendererEventListener.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/os/Handler;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:Landroidx/media3/exoplayer/audio/f0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;)V
    .locals 0
    .param p1    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    if-eqz p2, :cond_0

    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 15
    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/audio/f0$a;Z)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->e(Z)V

    .line 9
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/audio/f0$a;IJJ)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface/range {p0 .. p5}, Landroidx/media3/exoplayer/audio/f0;->C(IJJ)V

    .line 9
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/e;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->j(Landroidx/media3/exoplayer/e;)V

    .line 9
    return-void
.end method

.method public static d(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    monitor-enter p1

    .line 5
    monitor-exit p1

    .line 6
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 8
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->m(Landroidx/media3/exoplayer/e;)V

    .line 14
    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/c;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->y(Landroidx/media3/exoplayer/c;)V

    .line 9
    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/audio/f0$a;J)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1, p2}, Landroidx/media3/exoplayer/audio/f0;->t(J)V

    .line 9
    return-void
.end method

.method public static synthetic g(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->d(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 9
    return-void
.end method

.method public static synthetic h(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->o(Ljava/lang/Exception;)V

    .line 9
    return-void
.end method

.method public static synthetic i(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1, p2}, Landroidx/media3/exoplayer/audio/f0;->l(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->c(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 9
    return-void
.end method

.method public static synthetic k(Landroidx/media3/exoplayer/audio/f0$a;I)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->b(I)V

    .line 9
    return-void
.end method

.method public static synthetic l(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->f(Ljava/lang/Exception;)V

    .line 9
    return-void
.end method

.method public static synthetic m(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/String;JJ)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface/range {p0 .. p5}, Landroidx/media3/exoplayer/audio/f0;->i(Ljava/lang/String;JJ)V

    .line 9
    return-void
.end method

.method public static synthetic n(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/f0$a;->b:Landroidx/media3/exoplayer/audio/f0;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/f0;->h(Ljava/lang/String;)V

    .line 9
    return-void
.end method


# virtual methods
.method public A(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/c0;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/c0;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Z)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public B(IJJ)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/w;

    .line 7
    move-object v2, p0

    .line 8
    move v3, p1

    .line 9
    move-wide v4, p2

    .line 10
    move-wide v6, p4

    .line 11
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/audio/w;-><init>(Landroidx/media3/exoplayer/audio/f0$a;IJJ)V

    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    :cond_0
    return-void
.end method

.method public o(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/z;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/z;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/Exception;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public p(Landroidx/media3/exoplayer/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/t;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/t;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/c;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public q(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/s;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/s;-><init>(Landroidx/media3/exoplayer/audio/f0$a;I)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public r(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/a0;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/a0;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/Exception;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public s(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/x;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/x;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public t(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/y;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/y;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public u(Ljava/lang/String;JJ)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/d0;

    .line 7
    move-object v2, p0

    .line 8
    move-object v3, p1

    .line 9
    move-wide v4, p2

    .line 10
    move-wide v6, p4

    .line 11
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/audio/d0;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/String;JJ)V

    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    :cond_0
    return-void
.end method

.method public v(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/e0;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/e0;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Ljava/lang/String;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public w(Landroidx/media3/exoplayer/e;)V
    .locals 2

    .prologue
    .line 1
    monitor-enter p1

    .line 2
    monitor-exit p1

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/audio/u;

    .line 9
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/u;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/e;)V

    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    :cond_0
    return-void
.end method

.method public x(Landroidx/media3/exoplayer/e;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/r;

    .line 7
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/r;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/exoplayer/e;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public y(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V
    .locals 2
    .param p2    # Landroidx/media3/exoplayer/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/b0;

    .line 7
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/audio/b0;-><init>(Landroidx/media3/exoplayer/audio/f0$a;Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method

.method public z(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f0$a;->a:Landroid/os/Handler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/audio/v;

    .line 7
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/audio/v;-><init>(Landroidx/media3/exoplayer/audio/f0$a;J)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method
