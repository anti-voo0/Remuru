.class public Landroidx/media3/exoplayer/t3;
.super Ljava/lang/Object;
.source "ForwardingRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/h5;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/h5;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/h5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 6
    return-void
.end method


# virtual methods
.method public E(ILandroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/util/k;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/h5;->E(ILandroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/util/k;)V

    .line 6
    return-void
.end method

.method public F()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->F()V

    .line 6
    return-void
.end method

.method public G()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->G()V

    .line 6
    return-void
.end method

.method public K()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->K()V

    .line 6
    return-void
.end method

.method public L(J)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/h5;->L(J)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public N(JJ)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->N(JJ)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public O(Landroidx/media3/common/o4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/h5;->O(Landroidx/media3/common/o4;)V

    .line 6
    return-void
.end method

.method public P()Landroidx/media3/exoplayer/i5;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->P()Landroidx/media3/exoplayer/i5;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public R(FF)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/h5;->R(FF)V

    .line 6
    return-void
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->b()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->e()V

    .line 6
    return-void
.end method

.method public f(JJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->f(JJ)V

    .line 6
    return-void
.end method

.method public g()Landroidx/media3/exoplayer/source/q1;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->g()Landroidx/media3/exoplayer/source/q1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->getName()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getState()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->getState()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->i()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isReady()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->isReady()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k(Landroidx/media3/exoplayer/k5;[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object/from16 v3, p3

    .line 7
    move-wide/from16 v4, p4

    .line 9
    move/from16 v6, p6

    .line 11
    move/from16 v7, p7

    .line 13
    move-wide/from16 v8, p8

    .line 15
    move-wide/from16 v10, p10

    .line 17
    move-object/from16 v12, p12

    .line 19
    invoke-interface/range {v0 .. v12}, Landroidx/media3/exoplayer/h5;->k(Landroidx/media3/exoplayer/k5;[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 22
    return-void
.end method

.method public o(ILjava/lang/Object;)V
    .locals 1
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
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/e5$b;->o(ILjava/lang/Object;)V

    .line 6
    return-void
.end method

.method public p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-wide v3, p3

    .line 6
    move-wide v5, p5

    .line 7
    move-object v7, p7

    .line 8
    invoke-interface/range {v0 .. v7}, Landroidx/media3/exoplayer/h5;->p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 11
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->release()V

    .line 6
    return-void
.end method

.method public reset()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->reset()V

    .line 6
    return-void
.end method

.method public s()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->s()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public start()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->start()V

    .line 6
    return-void
.end method

.method public stop()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->stop()V

    .line 6
    return-void
.end method

.method public v(JZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/h5;->v(JZ)V

    .line 6
    return-void
.end method

.method public y()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->y()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public z()Landroidx/media3/exoplayer/x3;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/t3;->a:Landroidx/media3/exoplayer/h5;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5;->z()Landroidx/media3/exoplayer/x3;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
