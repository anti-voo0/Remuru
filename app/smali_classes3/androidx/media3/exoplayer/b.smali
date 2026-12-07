.class public abstract Landroidx/media3/exoplayer/b;
.super Ljava/lang/Object;
.source "BaseRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/h5;
.implements Landroidx/media3/exoplayer/i5;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:I

.field private final c:Landroidx/media3/exoplayer/s3;

.field private d:Landroidx/media3/exoplayer/k5;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:I

.field private f:Landroidx/media3/exoplayer/analytics/j4;

.field private g:Landroidx/media3/common/util/k;

.field private h:I

.field private i:Landroidx/media3/exoplayer/source/q1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:[Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:J

.field private l:J

.field private m:J

.field private n:Z

.field private o:Z

.field private p:Landroidx/media3/common/o4;

.field private q:Landroidx/media3/exoplayer/source/s0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private r:Landroidx/media3/exoplayer/i5$f;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/b;->a:Ljava/lang/Object;

    .line 11
    iput p1, p0, Landroidx/media3/exoplayer/b;->b:I

    .line 13
    new-instance p1, Landroidx/media3/exoplayer/s3;

    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/b;->c:Landroidx/media3/exoplayer/s3;

    .line 20
    const-wide/high16 v0, -0x8000000000000000L

    .line 22
    iput-wide v0, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 24
    sget-object p1, Landroidx/media3/common/o4;->a:Landroidx/media3/common/o4;

    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/b;->p:Landroidx/media3/common/o4;

    .line 28
    return-void
.end method

.method private s0(JZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/b;->n:Z

    .line 4
    iput-wide p1, p0, Landroidx/media3/exoplayer/b;->l:J

    .line 6
    iput-wide p1, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 8
    if-nez p4, :cond_1

    .line 10
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/b;->t0(J)I

    .line 13
    move-result p4

    .line 14
    if-eqz p4, :cond_0

    .line 16
    const/4 p4, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p4, v0

    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/b;->j0(JZZ)V

    .line 22
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iput-object v1, p0, Landroidx/media3/exoplayer/b;->r:Landroidx/media3/exoplayer/i5$f;

    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v1

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw v1
.end method

.method public final E(ILandroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/b;->e:I

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/b;->f:Landroidx/media3/exoplayer/analytics/j4;

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/b;->g:Landroidx/media3/common/util/k;

    .line 7
    return-void
.end method

.method public final G()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/b;->n:Z

    .line 4
    return-void
.end method

.method public final K()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->i:Landroidx/media3/exoplayer/source/q1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q1;->b()V

    .line 9
    return-void
.end method

.method public final O(Landroidx/media3/common/o4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->p:Landroidx/media3/common/o4;

    .line 3
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/media3/exoplayer/b;->p:Landroidx/media3/common/o4;

    .line 11
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/b;->q0(Landroidx/media3/common/o4;)V

    .line 14
    :cond_0
    return-void
.end method

.method public final P()Landroidx/media3/exoplayer/i5;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public final Q(Landroidx/media3/exoplayer/i5$f;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/b;->r:Landroidx/media3/exoplayer/i5$f;

    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p1
.end method

.method public S()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected final T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 1
    .param p2    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, p3}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method protected final U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 9
    .param p2    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-boolean v0, p0, Landroidx/media3/exoplayer/b;->o:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Landroidx/media3/exoplayer/b;->o:Z

    .line 10
    const/4 v1, 0x0

    .line 11
    :try_start_0
    invoke-interface {p0, p2}, Landroidx/media3/exoplayer/i5;->a(Landroidx/media3/common/m0;)I

    .line 14
    move-result v0
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    and-int/lit8 v0, v0, 0x7

    .line 17
    iput-boolean v1, p0, Landroidx/media3/exoplayer/b;->o:Z

    .line 19
    :goto_0
    move v5, v0

    .line 20
    goto :goto_1

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    iput-boolean v1, p0, Landroidx/media3/exoplayer/b;->o:Z

    .line 25
    throw p1

    .line 26
    :catch_0
    iput-boolean v1, p0, Landroidx/media3/exoplayer/b;->o:Z

    .line 28
    :cond_0
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    invoke-interface {p0}, Landroidx/media3/exoplayer/h5;->getName()Ljava/lang/String;

    .line 33
    move-result-object v2

    .line 34
    iget v3, p0, Landroidx/media3/exoplayer/b;->e:I

    .line 36
    iget-object v6, p0, Landroidx/media3/exoplayer/b;->q:Landroidx/media3/exoplayer/source/s0$b;

    .line 38
    move-object v1, p1

    .line 39
    move-object v4, p2

    .line 40
    move v7, p3

    .line 41
    move v8, p4

    .line 42
    invoke-static/range {v1 .. v8}, Landroidx/media3/exoplayer/ExoPlaybackException;->m(Ljava/lang/Throwable;Ljava/lang/String;ILandroidx/media3/common/m0;ILandroidx/media3/exoplayer/source/s0$b;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method protected final V()Landroidx/media3/common/util/k;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->g:Landroidx/media3/common/util/k;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method protected final W()Landroidx/media3/exoplayer/k5;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->d:Landroidx/media3/exoplayer/k5;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method protected final X()Landroidx/media3/exoplayer/s3;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->c:Landroidx/media3/exoplayer/s3;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/s3;->a()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->c:Landroidx/media3/exoplayer/s3;

    .line 8
    return-object v0
.end method

.method protected final Y()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->e:I

    .line 3
    return v0
.end method

.method protected final Z()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/b;->l:J

    .line 3
    return-wide v0
.end method

.method protected final a0()Landroidx/media3/exoplayer/source/s0$b;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->q:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    return-object v0
.end method

.method protected final b0()Landroidx/media3/exoplayer/analytics/j4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->f:Landroidx/media3/exoplayer/analytics/j4;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method protected final c0()[Landroidx/media3/common/m0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->j:[Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object v0
.end method

.method protected final d0()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/b;->k:J

    .line 3
    return-wide v0
.end method

.method public final e()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v2, v1

    .line 9
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->c:Landroidx/media3/exoplayer/s3;

    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/s3;->a()V

    .line 17
    iput v1, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/b;->i:Landroidx/media3/exoplayer/source/q1;

    .line 22
    iput-object v0, p0, Landroidx/media3/exoplayer/b;->j:[Landroidx/media3/common/m0;

    .line 24
    iput-boolean v1, p0, Landroidx/media3/exoplayer/b;->n:Z

    .line 26
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->g0()V

    .line 29
    iput-object v0, p0, Landroidx/media3/exoplayer/b;->q:Landroidx/media3/exoplayer/source/s0$b;

    .line 31
    return-void
.end method

.method protected final e0()Landroidx/media3/common/o4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->p:Landroidx/media3/common/o4;

    .line 3
    return-object v0
.end method

.method protected final f0()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-boolean v0, p0, Landroidx/media3/exoplayer/b;->n:Z

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->i:Landroidx/media3/exoplayer/source/q1;

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q1;->isReady()Z

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public final g()Landroidx/media3/exoplayer/source/q1;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->i:Landroidx/media3/exoplayer/source/q1;

    .line 3
    return-object v0
.end method

.method protected g0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final getState()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 3
    return v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->b:I

    .line 3
    return v0
.end method

.method protected h0(ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public final i()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 3
    const-wide/high16 v2, -0x8000000000000000L

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method protected i0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected j0(JZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public final k(Landroidx/media3/exoplayer/k5;[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget p5, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 3
    const/4 v0, 0x1

    .line 4
    if-nez p5, :cond_0

    .line 6
    move p5, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p5, 0x0

    .line 9
    :goto_0
    invoke-static {p5}, Lcom/google/common/base/j0;->g0(Z)V

    .line 12
    iput-object p1, p0, Landroidx/media3/exoplayer/b;->d:Landroidx/media3/exoplayer/k5;

    .line 14
    move-object/from16 v8, p12

    .line 16
    iput-object v8, p0, Landroidx/media3/exoplayer/b;->q:Landroidx/media3/exoplayer/source/s0$b;

    .line 18
    iput v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 20
    move/from16 p1, p7

    .line 22
    invoke-virtual {p0, p6, p1}, Landroidx/media3/exoplayer/b;->h0(ZZ)V

    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p2

    .line 27
    move-object v3, p3

    .line 28
    move-wide/from16 v4, p8

    .line 30
    move-wide/from16 v6, p10

    .line 32
    invoke-virtual/range {v1 .. v8}, Landroidx/media3/exoplayer/b;->p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 35
    invoke-direct {p0, v4, v5, p6, v0}, Landroidx/media3/exoplayer/b;->s0(JZZ)V

    .line 38
    return-void
.end method

.method protected k0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected final l0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/b;->r:Landroidx/media3/exoplayer/i5$f;

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-interface {v1, p0}, Landroidx/media3/exoplayer/i5$f;->a(Landroidx/media3/exoplayer/h5;)V

    .line 12
    :cond_0
    return-void

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v1
.end method

.method protected m0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected n0()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public o(ILjava/lang/Object;)V
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected o0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/b;->n:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-object p2, p0, Landroidx/media3/exoplayer/b;->i:Landroidx/media3/exoplayer/source/q1;

    .line 10
    iput-object p7, p0, Landroidx/media3/exoplayer/b;->q:Landroidx/media3/exoplayer/source/s0$b;

    .line 12
    iget-wide v0, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 14
    const-wide/high16 v2, -0x8000000000000000L

    .line 16
    cmp-long p2, v0, v2

    .line 18
    if-nez p2, :cond_0

    .line 20
    iput-wide p3, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 22
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/b;->j:[Landroidx/media3/common/m0;

    .line 24
    iput-wide p5, p0, Landroidx/media3/exoplayer/b;->k:J

    .line 26
    move-object v0, p0

    .line 27
    move-object v1, p1

    .line 28
    move-wide v2, p3

    .line 29
    move-wide v4, p5

    .line 30
    move-object v6, p7

    .line 31
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/b;->p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 34
    return-void
.end method

.method protected p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected q0(Landroidx/media3/common/o4;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected final r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->i:Landroidx/media3/exoplayer/source/q1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/q1;->o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 9
    move-result p3

    .line 10
    const/4 v0, -0x4

    .line 11
    if-ne p3, v0, :cond_2

    .line 13
    invoke-virtual {p2}, Landroidx/media3/decoder/a;->j()Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 19
    const-wide/high16 p1, -0x8000000000000000L

    .line 21
    iput-wide p1, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 23
    iget-boolean p1, p0, Landroidx/media3/exoplayer/b;->n:Z

    .line 25
    if-eqz p1, :cond_0

    .line 27
    return v0

    .line 28
    :cond_0
    const/4 p1, -0x3

    .line 29
    return p1

    .line 30
    :cond_1
    iget-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 32
    iget-wide v2, p0, Landroidx/media3/exoplayer/b;->k:J

    .line 34
    add-long/2addr v0, v2

    .line 35
    iput-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 37
    iget-wide p1, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 39
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 42
    move-result-wide p1

    .line 43
    iput-wide p1, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 45
    return p3

    .line 46
    :cond_2
    const/4 p2, -0x5

    .line 47
    if-ne p3, p2, :cond_3

    .line 49
    iget-object p2, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    iget-wide v0, p2, Landroidx/media3/common/m0;->u:J

    .line 56
    const-wide v2, 0x7fffffffffffffffL

    .line 61
    cmp-long v0, v0, v2

    .line 63
    if-eqz v0, :cond_3

    .line 65
    invoke-virtual {p2}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 68
    move-result-object v0

    .line 69
    iget-wide v1, p2, Landroidx/media3/common/m0;->u:J

    .line 71
    iget-wide v3, p0, Landroidx/media3/exoplayer/b;->k:J

    .line 73
    add-long/2addr v1, v3

    .line 74
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/m0$b;->E0(J)Landroidx/media3/common/m0$b;

    .line 77
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 80
    move-result-object p2

    .line 81
    iput-object p2, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 83
    :cond_3
    return p3
.end method

.method public final release()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->k0()V

    .line 14
    return-void
.end method

.method public final reset()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->c:Landroidx/media3/exoplayer/s3;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/exoplayer/s3;->a()V

    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->m0()V

    .line 19
    return-void
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/b;->n:Z

    .line 3
    return v0
.end method

.method public final start()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    const/4 v0, 0x2

    .line 12
    iput v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 14
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->n0()V

    .line 17
    return-void
.end method

.method public final stop()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    iput v2, p0, Landroidx/media3/exoplayer/b;->h:I

    .line 15
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->o0()V

    .line 18
    return-void
.end method

.method protected t0(J)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b;->i:Landroidx/media3/exoplayer/source/q1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-wide v1, p0, Landroidx/media3/exoplayer/b;->k:J

    .line 8
    sub-long/2addr p1, v1

    .line 9
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/q1;->r(J)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final v(JZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, p3}, Landroidx/media3/exoplayer/b;->s0(JZZ)V

    .line 5
    return-void
.end method

.method public final y()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/b;->m:J

    .line 3
    return-wide v0
.end method

.method public z()Landroidx/media3/exoplayer/x3;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
