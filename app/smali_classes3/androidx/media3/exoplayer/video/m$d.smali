.class final Landroidx/media3/exoplayer/video/m$d;
.super Ljava/lang/Object;
.source "PlaybackVideoGraphWrapper.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/VideoSink;
.implements Landroidx/media3/exoplayer/video/m$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# static fields
.field private static final s:I = 0x2


# instance fields
.field private final f:I

.field private final g:I

.field private h:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/f0;",
            ">;"
        }
    .end annotation
.end field

.field private i:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:I

.field private k:J

.field private l:J

.field private m:I

.field private n:Landroidx/media3/exoplayer/video/VideoSink$c;

.field private o:Ljava/util/concurrent/Executor;

.field private p:Z

.field private q:Z

.field final synthetic r:Landroidx/media3/exoplayer/video/m;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/video/m;Landroid/content/Context;I)V
    .locals 0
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
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p3, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 8
    invoke-static {p2}, Landroidx/media3/common/util/r1;->E0(Landroid/content/Context;)I

    .line 11
    move-result p1

    .line 12
    iput p1, p0, Landroidx/media3/exoplayer/video/m$d;->f:I

    .line 14
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->h:Lcom/google/common/collect/k6;

    .line 20
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m$d;->l:J

    .line 27
    sget-object p1, Landroidx/media3/exoplayer/video/VideoSink$c;->a:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 29
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->n:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 31
    invoke-static {}, Landroidx/media3/exoplayer/video/m;->c()Ljava/util/concurrent/Executor;

    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->o:Ljava/util/concurrent/Executor;

    .line 37
    return-void
.end method

.method public static synthetic D(Landroidx/media3/exoplayer/video/VideoSink$c;Landroidx/media3/common/b5;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/video/VideoSink$c;->a(Landroidx/media3/common/b5;)V

    .line 4
    return-void
.end method

.method public static E(Landroidx/media3/exoplayer/video/m$d;Landroidx/media3/exoplayer/video/VideoSink$c;Landroidx/media3/common/VideoFrameProcessingException;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    .line 6
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m$d;->i:Landroidx/media3/common/m0;

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-direct {v0, p2, p0}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 14
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/video/VideoSink$c;->b(Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;)V

    .line 17
    return-void
.end method

.method private F(Landroidx/media3/common/m0;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 7
    iget-object p1, p1, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 9
    invoke-static {v1, p1}, Landroidx/media3/exoplayer/video/m;->E(Landroidx/media3/exoplayer/video/m;Landroidx/media3/common/a0;)Landroidx/media3/common/a0;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    .line 16
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 19
    move-result-object v4

    .line 20
    iget p1, p0, Landroidx/media3/exoplayer/video/m$d;->j:I

    .line 22
    const/4 v0, 0x1

    .line 23
    if-ne p1, v0, :cond_0

    .line 25
    :goto_0
    move v3, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/4 v0, 0x2

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 31
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    iget v2, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 40
    iget-object v5, p0, Landroidx/media3/exoplayer/video/m$d;->h:Lcom/google/common/collect/k6;

    .line 42
    const-wide/16 v6, 0x0

    .line 44
    invoke-interface/range {v1 .. v7}, Landroidx/media3/common/a5;->l(IILandroidx/media3/common/m0;Ljava/util/List;J)V

    .line 47
    return-void
.end method


# virtual methods
.method public A()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/m;->J()V

    .line 6
    return-void
.end method

.method public B(Z)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-interface {v0}, Landroidx/media3/common/a5;->flush()V

    .line 17
    :cond_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/m$d;->l:J

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 26
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/m;->m(Landroidx/media3/exoplayer/video/m;Z)V

    .line 29
    const/4 p1, 0x0

    .line 30
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m$d;->p:Z

    .line 32
    return-void
.end method

.method public C(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->h(Landroidx/media3/exoplayer/video/m;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 11
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/m;->D(Landroidx/media3/exoplayer/video/m;Z)V

    .line 14
    :cond_0
    return-void
.end method

.method public a(Landroidx/media3/common/b5;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->n:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->o:Ljava/util/concurrent/Executor;

    .line 5
    new-instance v2, Landroidx/media3/exoplayer/video/q;

    .line 7
    invoke-direct {v2, v0, p1}, Landroidx/media3/exoplayer/video/q;-><init>(Landroidx/media3/exoplayer/video/VideoSink$c;Landroidx/media3/common/b5;)V

    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->r(Landroidx/media3/exoplayer/video/m;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public b0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    return v0
.end method

.method public c()Landroid/view/Surface;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    iget v1, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 17
    invoke-interface {v0, v1}, Landroidx/media3/common/a5;->g(I)Landroid/view/Surface;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public d(Landroidx/media3/common/VideoFrameProcessingException;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->n:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->o:Ljava/util/concurrent/Executor;

    .line 5
    new-instance v2, Landroidx/media3/exoplayer/video/n;

    .line 7
    invoke-direct {v2, p0, v0, p1}, Landroidx/media3/exoplayer/video/n;-><init>(Landroidx/media3/exoplayer/video/m$d;Landroidx/media3/exoplayer/video/VideoSink$c;Landroidx/media3/common/VideoFrameProcessingException;)V

    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method

.method public e()V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->p:Z

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 10
    invoke-static {v1}, Landroidx/media3/exoplayer/video/m;->k(Landroidx/media3/exoplayer/video/m;)J

    .line 13
    move-result-wide v1

    .line 14
    iget-object v3, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-static {v3, v4}, Landroidx/media3/exoplayer/video/m;->m(Landroidx/media3/exoplayer/video/m;Z)V

    .line 20
    iget-object v3, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 22
    invoke-static {v3}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-interface {v3}, Landroidx/media3/common/a5;->e()V

    .line 32
    iget-object v3, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 34
    invoke-static {v3, v1, v2}, Landroidx/media3/exoplayer/video/m;->l(Landroidx/media3/exoplayer/video/m;J)J

    .line 37
    if-eqz v0, :cond_1

    .line 39
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/m$d;->l()V

    .line 42
    :cond_1
    :goto_0
    return-void
.end method

.method public f(JJ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    iget-wide v1, p0, Landroidx/media3/exoplayer/video/m$d;->k:J

    .line 5
    add-long/2addr p1, v1

    .line 6
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/m;->C(Landroidx/media3/exoplayer/video/m;JJ)V

    .line 9
    return-void
.end method

.method public g()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->p:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 12
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    iget v1, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 21
    invoke-interface {v0, v1}, Landroidx/media3/common/a5;->k(I)V

    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->p:Z

    .line 27
    :cond_1
    :goto_0
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/video/u;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 7
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/m;->w(Landroidx/media3/exoplayer/video/m;Landroidx/media3/exoplayer/video/u;)V

    .line 10
    :cond_0
    return-void
.end method

.method public j()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->n:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->o:Ljava/util/concurrent/Executor;

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/video/o;

    .line 10
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/video/o;-><init>(Landroidx/media3/exoplayer/video/VideoSink$c;)V

    .line 13
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    return-void
.end method

.method public k()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->n:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->o:Ljava/util/concurrent/Executor;

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/video/r;

    .line 10
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/video/r;-><init>(Landroidx/media3/exoplayer/video/VideoSink$c;)V

    .line 13
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    return-void
.end method

.method public l()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    iget-wide v1, p0, Landroidx/media3/exoplayer/video/m$d;->l:J

    .line 5
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/video/m;->p(Landroidx/media3/exoplayer/video/m;J)J

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 10
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->k(Landroidx/media3/exoplayer/video/m;)J

    .line 13
    move-result-wide v0

    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 16
    invoke-static {v2}, Landroidx/media3/exoplayer/video/m;->o(Landroidx/media3/exoplayer/video/m;)J

    .line 19
    move-result-wide v2

    .line 20
    cmp-long v0, v0, v2

    .line 22
    if-ltz v0, :cond_0

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 26
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->q(Landroidx/media3/exoplayer/video/m;)V

    .line 29
    :cond_0
    return-void
.end method

.method public m(Landroidx/media3/common/m0;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 10
    iget v1, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 12
    invoke-static {v0, p1, v1}, Landroidx/media3/exoplayer/video/m;->j(Landroidx/media3/exoplayer/video/m;Landroidx/media3/common/m0;I)Z

    .line 15
    move-result p1

    .line 16
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 18
    return p1
.end method

.method public n()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->t(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/util/b1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/media3/common/util/b1;->l()I

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 15
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->v(Landroidx/media3/exoplayer/video/m;)V

    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v0, Landroidx/media3/common/util/b1;

    .line 21
    invoke-direct {v0}, Landroidx/media3/common/util/b1;-><init>()V

    .line 24
    const/4 v1, 0x1

    .line 25
    move v2, v1

    .line 26
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 28
    invoke-static {v3}, Landroidx/media3/exoplayer/video/m;->t(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/util/b1;

    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v3}, Landroidx/media3/common/util/b1;->l()I

    .line 35
    move-result v3

    .line 36
    if-lez v3, :cond_4

    .line 38
    iget-object v3, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 40
    invoke-static {v3}, Landroidx/media3/exoplayer/video/m;->t(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/util/b1;

    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Landroidx/media3/common/util/b1;->i()Ljava/lang/Object;

    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Landroidx/media3/exoplayer/video/m$i;

    .line 50
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    if-eqz v2, :cond_3

    .line 55
    iget v2, v3, Landroidx/media3/exoplayer/video/m$i;->b:I

    .line 57
    if-eqz v2, :cond_2

    .line 59
    if-ne v2, v1, :cond_1

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 64
    invoke-static {v2}, Landroidx/media3/exoplayer/video/m;->v(Landroidx/media3/exoplayer/video/m;)V

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    :goto_1
    new-instance v4, Landroidx/media3/exoplayer/video/m$i;

    .line 70
    iget-wide v5, v3, Landroidx/media3/exoplayer/video/m$i;->a:J

    .line 72
    const/4 v7, 0x0

    .line 73
    iget-wide v8, v3, Landroidx/media3/exoplayer/video/m$i;->c:J

    .line 75
    invoke-direct/range {v4 .. v9}, Landroidx/media3/exoplayer/video/m$i;-><init>(JIJ)V

    .line 78
    move-object v3, v4

    .line 79
    :goto_2
    const/4 v2, 0x0

    .line 80
    :cond_3
    iget-wide v4, v3, Landroidx/media3/exoplayer/video/m$i;->c:J

    .line 82
    invoke-virtual {v0, v4, v5, v3}, Landroidx/media3/common/util/b1;->a(JLjava/lang/Object;)V

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 88
    invoke-static {v1, v0}, Landroidx/media3/exoplayer/video/m;->u(Landroidx/media3/exoplayer/video/m;Landroidx/media3/common/util/b1;)Landroidx/media3/common/util/b1;

    .line 91
    return-void
.end method

.method public o(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/video/m;->c0(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V

    .line 6
    return-void
.end method

.method public onFirstFrameRendered()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->n:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$d;->o:Ljava/util/concurrent/Executor;

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/video/p;

    .line 10
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/video/p;-><init>(Landroidx/media3/exoplayer/video/VideoSink$c;)V

    .line 13
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    return-void
.end method

.method public p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->h(Landroidx/media3/exoplayer/video/m;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/m;->k0()V

    .line 14
    :cond_0
    return-void
.end method

.method public q(Ljava/util/List;)V
    .locals 1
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
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->h:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/collect/k6;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->h:Lcom/google/common/collect/k6;

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->i:Landroidx/media3/common/m0;

    .line 18
    if-eqz p1, :cond_1

    .line 20
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m$d;->F(Landroidx/media3/common/m0;)V

    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public r(F)V
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 7
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/m;->x(Landroidx/media3/exoplayer/video/m;F)V

    .line 10
    :cond_0
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/m;->V()V

    .line 6
    return-void
.end method

.method public s()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->h(Landroidx/media3/exoplayer/video/m;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/m;->j0()V

    .line 14
    :cond_0
    return-void
.end method

.method public t(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 7
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/m;->y(Landroidx/media3/exoplayer/video/m;I)V

    .line 10
    :cond_0
    return-void
.end method

.method public u(Landroid/graphics/Bitmap;Landroidx/media3/common/util/e1;)Z
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->B(Landroidx/media3/exoplayer/video/m;)Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 15
    return v1

    .line 16
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/video/m$h;

    .line 18
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/m$d;->k:J

    .line 20
    invoke-direct {v0, p2, v2, v3}, Landroidx/media3/exoplayer/video/m$h;-><init>(Landroidx/media3/common/util/e1;J)V

    .line 23
    iget-object p2, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 25
    invoke-static {p2}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    iget v2, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 34
    invoke-interface {p2, v2, p1, v0}, Landroidx/media3/common/a5;->m(ILandroid/graphics/Bitmap;Landroidx/media3/common/util/e1;)Z

    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_1

    .line 40
    return v1

    .line 41
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/m$h;->a()J

    .line 44
    move-result-wide p1

    .line 45
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    cmp-long v0, p1, v2

    .line 52
    const/4 v2, 0x1

    .line 53
    if-eqz v0, :cond_2

    .line 55
    move v1, v2

    .line 56
    :cond_2
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 59
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m$d;->l:J

    .line 61
    return v2
.end method

.method public v(Landroidx/media3/exoplayer/video/VideoSink$c;Ljava/util/concurrent/Executor;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->n:Landroidx/media3/exoplayer/video/VideoSink$c;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/video/m$d;->o:Ljava/util/concurrent/Executor;

    .line 5
    return-void
.end method

.method public w(ILandroidx/media3/common/m0;JILjava/util/List;)V
    .locals 6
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
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    invoke-static {p6}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 9
    move-result-object p6

    .line 10
    iput-object p6, p0, Landroidx/media3/exoplayer/video/m$d;->h:Lcom/google/common/collect/k6;

    .line 12
    iput p1, p0, Landroidx/media3/exoplayer/video/m$d;->j:I

    .line 14
    iput-object p2, p0, Landroidx/media3/exoplayer/video/m$d;->i:Landroidx/media3/common/m0;

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 18
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/video/m;->p(Landroidx/media3/exoplayer/video/m;J)J

    .line 26
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 28
    const/4 p6, 0x0

    .line 29
    invoke-static {p1, p6}, Landroidx/media3/exoplayer/video/m;->s(Landroidx/media3/exoplayer/video/m;Z)Z

    .line 32
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/video/m$d;->F(Landroidx/media3/common/m0;)V

    .line 35
    iget-wide p1, p0, Landroidx/media3/exoplayer/video/m$d;->l:J

    .line 37
    cmp-long p1, p1, v0

    .line 39
    if-nez p1, :cond_0

    .line 41
    const/4 p6, 0x1

    .line 42
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 44
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m;->h(Landroidx/media3/exoplayer/video/m;)Z

    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 50
    iget p1, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 52
    if-nez p1, :cond_1

    .line 54
    if-eqz p6, :cond_1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-void

    .line 58
    :cond_2
    :goto_0
    if-eqz p6, :cond_3

    .line 60
    const-wide/high16 p1, -0x4000000000000000L    # -2.0

    .line 62
    :goto_1
    move-wide v4, p1

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    iget-wide p1, p0, Landroidx/media3/exoplayer/video/m$d;->l:J

    .line 66
    const-wide/16 v0, 0x1

    .line 68
    add-long/2addr p1, v0

    .line 69
    goto :goto_1

    .line 70
    :goto_2
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 72
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m;->t(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/util/b1;

    .line 75
    move-result-object p1

    .line 76
    new-instance v0, Landroidx/media3/exoplayer/video/m$i;

    .line 78
    iget-wide v1, p0, Landroidx/media3/exoplayer/video/m$d;->k:J

    .line 80
    add-long/2addr v1, p3

    .line 81
    move v3, p5

    .line 82
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/video/m$i;-><init>(JIJ)V

    .line 85
    invoke-virtual {p1, v4, v5, v0}, Landroidx/media3/common/util/b1;->a(JLjava/lang/Object;)V

    .line 88
    return-void
.end method

.method public x(JLandroidx/media3/exoplayer/video/VideoSink$d;)Z
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/m$d;->k:J

    .line 8
    add-long/2addr p1, v0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->z(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/exoplayer/video/w;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/video/w;->c(J)J

    .line 18
    move-result-wide v0

    .line 19
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    cmp-long v4, v0, v2

    .line 26
    const/4 v5, 0x1

    .line 27
    if-eqz v4, :cond_0

    .line 29
    iget-object v4, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 31
    invoke-static {v4}, Landroidx/media3/exoplayer/video/m;->A(Landroidx/media3/exoplayer/video/m;)J

    .line 34
    move-result-wide v6

    .line 35
    cmp-long v2, v6, v2

    .line 37
    if-eqz v2, :cond_0

    .line 39
    iget-object v2, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 41
    invoke-static {v2}, Landroidx/media3/exoplayer/video/m;->A(Landroidx/media3/exoplayer/video/m;)J

    .line 44
    move-result-wide v2

    .line 45
    cmp-long v0, v0, v2

    .line 47
    if-gez v0, :cond_0

    .line 49
    iget v0, p0, Landroidx/media3/exoplayer/video/m$d;->m:I

    .line 51
    const/4 v1, 0x2

    .line 52
    if-ge v0, v1, :cond_0

    .line 54
    add-int/2addr v0, v5

    .line 55
    iput v0, p0, Landroidx/media3/exoplayer/video/m$d;->m:I

    .line 57
    invoke-interface {p3}, Landroidx/media3/exoplayer/video/VideoSink$d;->a()V

    .line 60
    return v5

    .line 61
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 63
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->B(Landroidx/media3/exoplayer/video/m;)Z

    .line 66
    move-result v0

    .line 67
    const/4 v1, 0x0

    .line 68
    if-nez v0, :cond_1

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 73
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    iget v2, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 82
    invoke-interface {v0, v2}, Landroidx/media3/common/a5;->p(I)I

    .line 85
    move-result v0

    .line 86
    iget v2, p0, Landroidx/media3/exoplayer/video/m$d;->f:I

    .line 88
    if-lt v0, v2, :cond_2

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 93
    invoke-static {v0}, Landroidx/media3/exoplayer/video/m;->G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;

    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    iget v2, p0, Landroidx/media3/exoplayer/video/m$d;->g:I

    .line 102
    invoke-interface {v0, v2}, Landroidx/media3/common/a5;->c(I)Z

    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_3

    .line 108
    :goto_0
    return v1

    .line 109
    :cond_3
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m$d;->l:J

    .line 111
    const-wide/16 v2, 0x3e8

    .line 113
    mul-long/2addr p1, v2

    .line 114
    invoke-interface {p3, p1, p2}, Landroidx/media3/exoplayer/video/VideoSink$d;->b(J)V

    .line 117
    iput v1, p0, Landroidx/media3/exoplayer/video/m$d;->m:I

    .line 119
    return v5
.end method

.method public y(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m$d;->k:J

    .line 3
    return-void
.end method

.method public z(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$d;->r:Landroidx/media3/exoplayer/video/m;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/m$d;->q:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/m;->n(Landroidx/media3/exoplayer/video/m;Z)Z

    .line 15
    move-result p1

    .line 16
    return p1
.end method
