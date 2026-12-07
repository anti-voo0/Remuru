.class public final Landroidx/media3/exoplayer/source/e0;
.super Ljava/lang/Object;
.source "MaskingMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0;
.implements Landroidx/media3/exoplayer/source/r0$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/e0$a;
    }
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/source/s0$b;

.field private final b:J

.field private final c:Landroidx/media3/exoplayer/upstream/b;

.field private d:Landroidx/media3/exoplayer/source/s0;

.field private e:Landroidx/media3/exoplayer/source/r0;

.field private f:Landroidx/media3/exoplayer/source/r0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Landroidx/media3/exoplayer/source/e0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Z

.field private i:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/e0;->c:Landroidx/media3/exoplayer/upstream/b;

    .line 8
    iput-wide p3, p0, Landroidx/media3/exoplayer/source/e0;->b:J

    .line 10
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/e0;->i:J

    .line 17
    return-void
.end method

.method private q(J)J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/e0;->i:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-eqz v2, :cond_0

    .line 12
    return-wide v0

    .line 13
    :cond_0
    return-wide p1
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->a()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public b(Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/e0;->b:J

    .line 3
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/source/e0;->q(J)J

    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/source/e0;->d:Landroidx/media3/exoplayer/source/s0;

    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v3, p0, Landroidx/media3/exoplayer/source/e0;->c:Landroidx/media3/exoplayer/upstream/b;

    .line 14
    invoke-interface {v2, p1, v3, v0, v1}, Landroidx/media3/exoplayer/source/s0;->D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 20
    iget-object v2, p0, Landroidx/media3/exoplayer/source/e0;->f:Landroidx/media3/exoplayer/source/r0$a;

    .line 22
    if-eqz v2, :cond_0

    .line 24
    invoke-interface {p1, p0, v0, v1}, Landroidx/media3/exoplayer/source/r0;->v(Landroidx/media3/exoplayer/source/r0$a;J)V

    .line 27
    :cond_0
    return-void
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/r0;->c(JLandroidx/media3/exoplayer/o5;)J

    .line 11
    move-result-wide p1

    .line 12
    return-wide p1
.end method

.method public d()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public e(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->e(J)V

    .line 11
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r0;->f(Landroidx/media3/exoplayer/w3;)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->g()J

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public h(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/e0;->f:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast p1, Landroidx/media3/exoplayer/source/r0$a;

    .line 8
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 11
    iget-object p1, p0, Landroidx/media3/exoplayer/source/e0;->g:Landroidx/media3/exoplayer/source/e0$a;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 17
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/source/e0$a;->a(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 20
    :cond_0
    return-void
.end method

.method public i(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/media3/common/StreamKey;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r0;->i(Ljava/util/List;)Ljava/util/List;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public j(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->j(J)J

    .line 11
    move-result-wide p1

    .line 12
    return-wide p1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->k()J

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public l(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->l(J)J

    .line 8
    move-result-wide p1

    .line 9
    return-wide p1

    .line 10
    :cond_0
    const-wide/high16 p1, -0x8000000000000000L

    .line 12
    return-wide p1
.end method

.method public bridge synthetic m(Landroidx/media3/exoplayer/source/r1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/e0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method

.method public n()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/e0;->i:J

    .line 3
    return-wide v0
.end method

.method public o()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/e0;->b:J

    .line 3
    return-wide v0
.end method

.method public p()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/e0;->f:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    invoke-static {p1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 9
    return-void
.end method

.method public s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 12

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/e0;->i:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v4, v0, v2

    .line 10
    if-eqz v4, :cond_0

    .line 12
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/e0;->b:J

    .line 14
    cmp-long v4, p5, v4

    .line 16
    if-nez v4, :cond_0

    .line 18
    move-wide v10, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide/from16 v10, p5

    .line 22
    :goto_0
    iput-wide v2, p0, Landroidx/media3/exoplayer/source/e0;->i:J

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 26
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-object v5, v0

    .line 30
    check-cast v5, Landroidx/media3/exoplayer/source/r0;

    .line 32
    move-object v6, p1

    .line 33
    move-object v7, p2

    .line 34
    move-object v8, p3

    .line 35
    move-object/from16 v9, p4

    .line 37
    invoke-interface/range {v5 .. v11}, Landroidx/media3/exoplayer/source/r0;->s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 40
    move-result-wide p1

    .line 41
    return-wide p1
.end method

.method public t(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/e0;->i:J

    .line 3
    return-void
.end method

.method public u()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->u()V

    .line 8
    return-void

    .line 9
    :catch_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->d:Landroidx/media3/exoplayer/source/s0;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/s0;->v()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    return-void

    .line 19
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/e0;->g:Landroidx/media3/exoplayer/source/e0$a;

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/e0;->h:Z

    .line 25
    if-nez v2, :cond_1

    .line 27
    const/4 v2, 0x1

    .line 28
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/e0;->h:Z

    .line 30
    iget-object v2, p0, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 32
    invoke-interface {v1, v2, v0}, Landroidx/media3/exoplayer/source/e0$a;->b(Landroidx/media3/exoplayer/source/s0$b;Ljava/io/IOException;)V

    .line 35
    :cond_1
    return-void

    .line 36
    :cond_2
    throw v0
.end method

.method public v(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/e0;->f:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-wide p2, p0, Landroidx/media3/exoplayer/source/e0;->b:J

    .line 9
    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/source/e0;->q(J)J

    .line 12
    move-result-wide p2

    .line 13
    invoke-interface {p1, p0, p2, p3}, Landroidx/media3/exoplayer/source/r0;->v(Landroidx/media3/exoplayer/source/r0$a;J)V

    .line 16
    :cond_0
    return-void
.end method

.method public w()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->d:Landroidx/media3/exoplayer/source/s0;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 12
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 15
    :cond_0
    return-void
.end method

.method public x(JZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->e:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/r0;

    .line 8
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/r0;->x(JZ)V

    .line 11
    return-void
.end method

.method public y(Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/e0;->d:Landroidx/media3/exoplayer/source/s0;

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
    iput-object p1, p0, Landroidx/media3/exoplayer/source/e0;->d:Landroidx/media3/exoplayer/source/s0;

    .line 13
    return-void
.end method

.method public z(Landroidx/media3/exoplayer/source/e0$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/e0;->g:Landroidx/media3/exoplayer/source/e0$a;

    .line 3
    return-void
.end method
