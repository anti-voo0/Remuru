.class public abstract Landroidx/media3/exoplayer/b5;
.super Ljava/lang/Object;
.source "NoSampleRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/h5;
.implements Landroidx/media3/exoplayer/i5;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private a:Landroidx/media3/exoplayer/k5;

.field private b:I

.field private c:I

.field private d:Landroidx/media3/exoplayer/source/q1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final E(ILandroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/b5;->b:I

    .line 3
    return-void
.end method

.method public final G()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/b5;->e:Z

    .line 4
    return-void
.end method

.method public final K()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected M()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public O(Landroidx/media3/common/o4;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final P()Landroidx/media3/exoplayer/i5;
    .locals 0

    .prologue
    .line 1
    return-object p0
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

.method protected T()V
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

.method protected U()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public a(Landroidx/media3/common/m0;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1, p1, p1, p1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected final c()Landroidx/media3/exoplayer/k5;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b5;->a:Landroidx/media3/exoplayer/k5;

    .line 3
    return-object v0
.end method

.method protected final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b5;->b:I

    .line 3
    return v0
.end method

.method public final e()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b5;->c:I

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
    iput v1, p0, Landroidx/media3/exoplayer/b5;->c:I

    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/b5;->d:Landroidx/media3/exoplayer/source/q1;

    .line 17
    iput-boolean v1, p0, Landroidx/media3/exoplayer/b5;->e:Z

    .line 19
    return-void
.end method

.method public final g()Landroidx/media3/exoplayer/source/q1;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b5;->d:Landroidx/media3/exoplayer/source/q1;

    .line 3
    return-object v0
.end method

.method public final getState()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b5;->c:I

    .line 3
    return v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x2

    .line 2
    return v0
.end method

.method public final i()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public isReady()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected j()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final k(Landroidx/media3/exoplayer/k5;[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JZZJJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget p4, p0, Landroidx/media3/exoplayer/b5;->c:I

    .line 3
    const/4 p5, 0x1

    .line 4
    if-nez p4, :cond_0

    .line 6
    move p4, p5

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p4, 0x0

    .line 9
    :goto_0
    invoke-static {p4}, Lcom/google/common/base/j0;->g0(Z)V

    .line 12
    iput-object p1, p0, Landroidx/media3/exoplayer/b5;->a:Landroidx/media3/exoplayer/k5;

    .line 14
    iput p5, p0, Landroidx/media3/exoplayer/b5;->c:I

    .line 16
    move-object v0, p0

    .line 17
    move-object v1, p2

    .line 18
    move-object v2, p3

    .line 19
    move-wide/from16 v3, p8

    .line 21
    move-wide/from16 v5, p10

    .line 23
    move-object/from16 v7, p12

    .line 25
    invoke-virtual/range {v0 .. v7}, Landroidx/media3/exoplayer/b5;->p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V

    .line 28
    return-void
.end method

.method protected n(Z)V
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

.method public final p([Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/q1;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/b5;->e:Z

    .line 3
    xor-int/lit8 p1, p1, 0x1

    .line 5
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-object p2, p0, Landroidx/media3/exoplayer/b5;->d:Landroidx/media3/exoplayer/source/q1;

    .line 10
    return-void
.end method

.method protected r(JZZ)V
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

.method public final reset()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b5;->c:I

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
    return-void
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/b5;->e:Z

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
    iget v0, p0, Landroidx/media3/exoplayer/b5;->c:I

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
    iput v0, p0, Landroidx/media3/exoplayer/b5;->c:I

    .line 14
    return-void
.end method

.method public final stop()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b5;->c:I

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
    iput v2, p0, Landroidx/media3/exoplayer/b5;->c:I

    .line 15
    return-void
.end method

.method public final v(JZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Landroidx/media3/exoplayer/b5;->e:Z

    .line 4
    return-void
.end method

.method protected x(J)V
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

.method public y()J
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, -0x8000000000000000L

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
