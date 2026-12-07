.class final Landroidx/media3/exoplayer/video/f;
.super Ljava/lang/Object;
.source "DefaultVideoSink.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/VideoSink;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/f$b;
    }
.end annotation


# instance fields
.field private final f:Landroidx/media3/exoplayer/video/v;

.field private final g:Landroidx/media3/exoplayer/video/w;

.field private final h:Landroidx/media3/exoplayer/video/f0;

.field private final i:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Landroidx/media3/exoplayer/video/VideoSink$d;",
            ">;"
        }
    .end annotation
.end field

.field private j:Landroid/view/Surface;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Landroidx/media3/common/m0;

.field private l:J

.field private m:Landroidx/media3/exoplayer/video/VideoSink$c;

.field private n:Ljava/util/concurrent/Executor;

.field private o:Landroidx/media3/exoplayer/video/u;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/video/v;Landroidx/media3/exoplayer/video/w;Landroidx/media3/common/util/k;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/video/f;->g:Landroidx/media3/exoplayer/video/w;

    .line 8
    invoke-virtual {p1, p3}, Landroidx/media3/exoplayer/video/v;->n(Landroidx/media3/common/util/k;)V

    .line 11
    new-instance p3, Landroidx/media3/exoplayer/video/f0;

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/video/f$b;

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/video/f$b;-><init>(Landroidx/media3/exoplayer/video/f;Landroidx/media3/exoplayer/video/f$a;)V

    .line 19
    invoke-direct {p3, v0, p1, p2}, Landroidx/media3/exoplayer/video/f0;-><init>(Landroidx/media3/exoplayer/video/f0$a;Landroidx/media3/exoplayer/video/v;Landroidx/media3/exoplayer/video/w;)V

    .line 22
    iput-object p3, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 24
    new-instance p1, Ljava/util/ArrayDeque;

    .line 26
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 29
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->i:Ljava/util/Queue;

    .line 31
    new-instance p1, Landroidx/media3/common/m0$b;

    .line 33
    invoke-direct {p1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 36
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->k:Landroidx/media3/common/m0;

    .line 42
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/f;->l:J

    .line 49
    sget-object p1, Landroidx/media3/exoplayer/video/VideoSink$c;->a:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 51
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->m:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 53
    new-instance p1, Landroidx/media3/exoplayer/video/c;

    .line 55
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 58
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->n:Ljava/util/concurrent/Executor;

    .line 60
    new-instance p1, Landroidx/media3/exoplayer/video/d;

    .line 62
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 65
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->o:Landroidx/media3/exoplayer/video/u;

    .line 67
    return-void
.end method

.method static synthetic D(Landroidx/media3/exoplayer/video/f;)Landroidx/media3/exoplayer/video/u;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f;->o:Landroidx/media3/exoplayer/video/u;

    .line 3
    return-object p0
.end method

.method static synthetic E(Landroidx/media3/exoplayer/video/f;)Ljava/util/Queue;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f;->i:Ljava/util/Queue;

    .line 3
    return-object p0
.end method

.method static synthetic F(Landroidx/media3/exoplayer/video/f;)Landroidx/media3/exoplayer/video/VideoSink$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f;->m:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    return-object p0
.end method

.method private static synthetic G(Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic H(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic a(Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/video/f;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f;->m:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    invoke-interface {p0}, Landroidx/media3/exoplayer/video/VideoSink$c;->k()V

    .line 6
    return-void
.end method

.method public static synthetic i(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method static synthetic j(Landroidx/media3/exoplayer/video/f;)Ljava/util/concurrent/Executor;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f;->n:Ljava/util/concurrent/Executor;

    .line 3
    return-object p0
.end method

.method static synthetic k(Landroidx/media3/exoplayer/video/f;)Landroid/view/Surface;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/f;->j:Landroid/view/Surface;

    .line 3
    return-object p0
.end method


# virtual methods
.method public A()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/video/f;->j:Landroid/view/Surface;

    .line 4
    iget-object v1, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 6
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/v;->p(Landroid/view/Surface;)V

    .line 9
    return-void
.end method

.method public B(Z)V
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/v;->l()V

    .line 8
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f;->g:Landroidx/media3/exoplayer/video/w;

    .line 10
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 13
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 15
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/f0;->b()V

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f;->i:Ljava/util/Queue;

    .line 20
    invoke-interface {p1}, Ljava/util/Collection;->clear()V

    .line 23
    return-void
.end method

.method public C(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/v;->f(Z)V

    .line 6
    return-void
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/f0;->d()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public c()Landroid/view/Surface;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->j:Landroid/view/Surface;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method public f(JJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/f0;->j(JJ)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    .line 10
    iget-object p3, p0, Landroidx/media3/exoplayer/video/f;->k:Landroidx/media3/common/m0;

    .line 12
    invoke-direct {p2, p1, p3}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 15
    throw p2
.end method

.method public g()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/video/u;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->o:Landroidx/media3/exoplayer/video/u;

    .line 3
    return-void
.end method

.method public l()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/f0;->l()V

    .line 6
    return-void
.end method

.method public m(Landroidx/media3/common/m0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public n()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->a()V

    .line 6
    return-void
.end method

.method public o(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->j:Landroid/view/Surface;

    .line 3
    iget-object p2, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 5
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/v;->p(Landroid/view/Surface;)V

    .line 8
    return-void
.end method

.method public p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->g:Landroidx/media3/exoplayer/video/w;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->j()V

    .line 11
    return-void
.end method

.method public q(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/v;->q(F)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public s()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->g:Landroidx/media3/exoplayer/video/w;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/v;->i()V

    .line 11
    return-void
.end method

.method public t(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/v;->m(I)V

    .line 6
    return-void
.end method

.method public u(Landroid/graphics/Bitmap;Landroidx/media3/common/util/e1;)Z
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public v(Landroidx/media3/exoplayer/video/VideoSink$c;Ljava/util/concurrent/Executor;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f;->m:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/video/f;->n:Ljava/util/concurrent/Executor;

    .line 5
    return-void
.end method

.method public w(ILandroidx/media3/common/m0;JILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/m0;",
            "JI",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p6}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iget p1, p2, Landroidx/media3/common/m0;->w:I

    .line 10
    iget-object p6, p0, Landroidx/media3/exoplayer/video/f;->k:Landroidx/media3/common/m0;

    .line 12
    iget v0, p6, Landroidx/media3/common/m0;->w:I

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget v0, p2, Landroidx/media3/common/m0;->x:I

    .line 18
    iget p6, p6, Landroidx/media3/common/m0;->x:I

    .line 20
    if-eq v0, p6, :cond_1

    .line 22
    :cond_0
    iget-object p6, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 24
    iget v0, p2, Landroidx/media3/common/m0;->x:I

    .line 26
    invoke-virtual {p6, p1, v0}, Landroidx/media3/exoplayer/video/f0;->i(II)V

    .line 29
    :cond_1
    iget p1, p2, Landroidx/media3/common/m0;->A:F

    .line 31
    iget-object p6, p0, Landroidx/media3/exoplayer/video/f;->k:Landroidx/media3/common/m0;

    .line 33
    iget p6, p6, Landroidx/media3/common/m0;->A:F

    .line 35
    cmpl-float p6, p1, p6

    .line 37
    if-eqz p6, :cond_2

    .line 39
    iget-object p6, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 41
    invoke-virtual {p6, p1}, Landroidx/media3/exoplayer/video/v;->o(F)V

    .line 44
    :cond_2
    iput-object p2, p0, Landroidx/media3/exoplayer/video/f;->k:Landroidx/media3/common/m0;

    .line 46
    iget-wide p1, p0, Landroidx/media3/exoplayer/video/f;->l:J

    .line 48
    cmp-long p1, p3, p1

    .line 50
    if-eqz p1, :cond_3

    .line 52
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 54
    invoke-virtual {p1, p5, p3, p4}, Landroidx/media3/exoplayer/video/f0;->h(IJ)V

    .line 57
    iput-wide p3, p0, Landroidx/media3/exoplayer/video/f;->l:J

    .line 59
    :cond_3
    return-void
.end method

.method public x(JLandroidx/media3/exoplayer/video/VideoSink$d;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->i:Ljava/util/Queue;

    .line 3
    invoke-interface {v0, p3}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p3, p0, Landroidx/media3/exoplayer/video/f;->h:Landroidx/media3/exoplayer/video/f0;

    .line 8
    invoke-virtual {p3, p1, p2}, Landroidx/media3/exoplayer/video/f0;->g(J)V

    .line 11
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f;->n:Ljava/util/concurrent/Executor;

    .line 13
    new-instance p2, Landroidx/media3/exoplayer/video/e;

    .line 15
    invoke-direct {p2, p0}, Landroidx/media3/exoplayer/video/e;-><init>(Landroidx/media3/exoplayer/video/f;)V

    .line 18
    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1
.end method

.method public y(J)V
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public z(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f;->f:Landroidx/media3/exoplayer/video/v;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/v;->e(Z)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
