.class public interface abstract Landroidx/media3/exoplayer/v3;
.super Ljava/lang/Object;
.source "LoadControl.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/v3$a;
    }
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/source/s0$b;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    new-instance v1, Ljava/lang/Object;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;)V

    .line 11
    sput-object v0, Landroidx/media3/exoplayer/v3;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 13
    return-void
.end method


# virtual methods
.method public b()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "onReleased not implemented"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public c()Z
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "retainBackBufferFromKeyframe not implemented"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public d([Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "onTracksSelected not implemented"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public e()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "onPrepared not implemented"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public f(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/v3;->e()V

    .line 4
    const/4 p1, 0x0

    .line 5
    throw p1
.end method

.method public g(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;[Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p3, p4, p5}, Landroidx/media3/exoplayer/v3;->d([Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    throw p1
.end method

.method public h(Landroidx/media3/exoplayer/v3$a;)Z
    .locals 6

    .prologue
    .line 1
    iget-wide v1, p1, Landroidx/media3/exoplayer/v3$a;->d:J

    .line 3
    iget-wide v3, p1, Landroidx/media3/exoplayer/v3$a;->e:J

    .line 5
    iget v5, p1, Landroidx/media3/exoplayer/v3$a;->f:F

    .line 7
    move-object v0, p0

    .line 8
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/v3;->k(JJF)Z

    .line 11
    const/4 p1, 0x0

    .line 12
    throw p1
.end method

.method public i(Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;[Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    move-object p1, p0

    .line 2
    invoke-interface/range {p1 .. p6}, Landroidx/media3/exoplayer/v3;->g(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;[Landroidx/media3/exoplayer/h5;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V

    .line 5
    return-void
.end method

.method public j(Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;J)Z
    .locals 0

    .prologue
    .line 1
    const-string p1, "LoadControl"

    .line 3
    const-string p2, "shouldContinuePreloading needs to be implemented when playlist preloading is enabled"

    .line 5
    invoke-static {p1, p2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method public k(JJF)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "shouldContinueLoading not implemented"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public l(Landroidx/media3/exoplayer/analytics/j4;)J
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/v3;->n()J

    .line 4
    const/4 p1, 0x0

    .line 5
    throw p1
.end method

.method public m(Landroidx/media3/exoplayer/v3$a;)Z
    .locals 9

    .prologue
    .line 1
    iget-object v1, p1, Landroidx/media3/exoplayer/v3$a;->b:Landroidx/media3/common/o4;

    .line 3
    iget-object v2, p1, Landroidx/media3/exoplayer/v3$a;->c:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    iget-wide v3, p1, Landroidx/media3/exoplayer/v3$a;->e:J

    .line 7
    iget v5, p1, Landroidx/media3/exoplayer/v3$a;->f:F

    .line 9
    iget-boolean v6, p1, Landroidx/media3/exoplayer/v3$a;->h:Z

    .line 11
    iget-wide v7, p1, Landroidx/media3/exoplayer/v3$a;->i:J

    .line 13
    move-object v0, p0

    .line 14
    invoke-interface/range {v0 .. v8}, Landroidx/media3/exoplayer/v3;->t(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JFZJ)Z

    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public n()J
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "getBackBufferDurationUs not implemented"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public o(JFZJ)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "shouldStartPlayback not implemented"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public p(Landroidx/media3/exoplayer/v3$a;Landroidx/media3/exoplayer/source/f2;[Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "onTracksSelected not implemented"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public q()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "onStopped not implemented"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public r(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/v3;->b()V

    .line 4
    const/4 p1, 0x0

    .line 5
    throw p1
.end method

.method public s(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/v3;->q()V

    .line 4
    const/4 p1, 0x0

    .line 5
    throw p1
.end method

.method public t(Landroidx/media3/common/o4;Landroidx/media3/exoplayer/source/s0$b;JFZJ)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    move-object p1, p0

    .line 2
    move-wide p2, p3

    .line 3
    move p4, p5

    .line 4
    move p5, p6

    .line 5
    move-wide p6, p7

    .line 6
    invoke-interface/range {p1 .. p7}, Landroidx/media3/exoplayer/v3;->o(JFZJ)Z

    .line 9
    const/4 p1, 0x0

    .line 10
    throw p1
.end method

.method public abstract u(Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/upstream/b;
.end method

.method public v(Landroidx/media3/exoplayer/analytics/j4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/v3;->c()Z

    .line 4
    const/4 p1, 0x0

    .line 5
    throw p1
.end method
