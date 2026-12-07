.class final Landroidx/media3/exoplayer/video/f0;
.super Ljava/lang/Object;
.source "VideoFrameRenderControl.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/f0$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/video/f0$a;

.field private final b:Landroidx/media3/exoplayer/video/v;

.field private final c:Landroidx/media3/exoplayer/video/v$b;

.field private final d:Landroidx/media3/common/util/b1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b1<",
            "Landroidx/media3/common/b5;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Landroidx/media3/common/util/b1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b1<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroidx/media3/common/util/e0;

.field private final g:Landroidx/media3/exoplayer/video/w;

.field private h:J

.field private i:J

.field private j:J

.field private k:Landroidx/media3/common/b5;

.field private l:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/video/f0$a;Landroidx/media3/exoplayer/video/v;Landroidx/media3/exoplayer/video/w;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f0;->a:Landroidx/media3/exoplayer/video/f0$a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/video/f0;->b:Landroidx/media3/exoplayer/video/v;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/video/f0;->g:Landroidx/media3/exoplayer/video/w;

    .line 10
    new-instance p1, Landroidx/media3/exoplayer/video/v$b;

    .line 12
    invoke-direct {p1}, Landroidx/media3/exoplayer/video/v$b;-><init>()V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f0;->c:Landroidx/media3/exoplayer/video/v$b;

    .line 17
    new-instance p1, Landroidx/media3/common/util/b1;

    .line 19
    invoke-direct {p1}, Landroidx/media3/common/util/b1;-><init>()V

    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f0;->d:Landroidx/media3/common/util/b1;

    .line 24
    new-instance p1, Landroidx/media3/common/util/b1;

    .line 26
    invoke-direct {p1}, Landroidx/media3/common/util/b1;-><init>()V

    .line 29
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f0;->e:Landroidx/media3/common/util/b1;

    .line 31
    new-instance p1, Landroidx/media3/common/util/e0;

    .line 33
    invoke-direct {p1}, Landroidx/media3/common/util/e0;-><init>()V

    .line 36
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 38
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 45
    sget-object p3, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    .line 47
    iput-object p3, p0, Landroidx/media3/exoplayer/video/f0;->k:Landroidx/media3/common/b5;

    .line 49
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/f0;->i:J

    .line 51
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/f0;->j:J

    .line 53
    return-void
.end method

.method private a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/e0;->g()J

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->a:Landroidx/media3/exoplayer/video/f0$a;

    .line 8
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/f0$a;->c()V

    .line 11
    return-void
.end method

.method private static c(Landroidx/media3/common/util/b1;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/media3/common/util/b1<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/b1;->l()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-lez v0, :cond_0

    .line 8
    move v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 14
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/common/util/b1;->l()I

    .line 17
    move-result v0

    .line 18
    if-le v0, v1, :cond_1

    .line 20
    invoke-virtual {p0}, Landroidx/media3/common/util/b1;->i()Ljava/lang/Object;

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/b1;->i()Ljava/lang/Object;

    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    return-object p0
.end method

.method private e(J)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->e:Landroidx/media3/common/util/b1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/util/b1;->j(J)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Long;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 14
    move-result-wide v0

    .line 15
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/f0;->l:J

    .line 17
    cmp-long p2, v0, v2

    .line 19
    if-eqz p2, :cond_0

    .line 21
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 24
    move-result-wide p1

    .line 25
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/f0;->l:J

    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method private f(J)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->d:Landroidx/media3/common/util/b1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/util/b1;->j(J)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/common/b5;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    sget-object p2, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    .line 13
    invoke-virtual {p1, p2}, Landroidx/media3/common/b5;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_0

    .line 19
    iget-object p2, p0, Landroidx/media3/exoplayer/video/f0;->k:Landroidx/media3/common/b5;

    .line 21
    invoke-virtual {p1, p2}, Landroidx/media3/common/b5;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_0

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/video/f0;->k:Landroidx/media3/common/b5;

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method private k(Z)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/e0;->g()J

    .line 6
    move-result-wide v4

    .line 7
    invoke-direct {p0, v4, v5}, Landroidx/media3/exoplayer/video/f0;->f(J)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->a:Landroidx/media3/exoplayer/video/f0$a;

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/video/f0;->k:Landroidx/media3/common/b5;

    .line 17
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/video/f0$a;->a(Landroidx/media3/common/b5;)V

    .line 20
    :cond_0
    if-eqz p1, :cond_1

    .line 22
    sget-object p1, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 24
    invoke-interface {p1}, Landroidx/media3/common/util/k;->nanoTime()J

    .line 27
    move-result-wide v0

    .line 28
    :goto_0
    move-wide v2, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f0;->c:Landroidx/media3/exoplayer/video/v$b;

    .line 32
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/v$b;->g()J

    .line 35
    move-result-wide v0

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/video/f0;->a:Landroidx/media3/exoplayer/video/f0$a;

    .line 39
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f0;->b:Landroidx/media3/exoplayer/video/v;

    .line 41
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/v;->h()Z

    .line 44
    move-result v6

    .line 45
    invoke-interface/range {v1 .. v6}, Landroidx/media3/exoplayer/video/f0$a;->b(JJZ)V

    .line 48
    return-void
.end method


# virtual methods
.method public b()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/e0;->c()V

    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 13
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->i:J

    .line 15
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->j:J

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->e:Landroidx/media3/common/util/b1;

    .line 19
    invoke-virtual {v0}, Landroidx/media3/common/util/b1;->l()I

    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_0

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->e:Landroidx/media3/common/util/b1;

    .line 27
    invoke-static {v0}, Landroidx/media3/exoplayer/video/f0;->c(Landroidx/media3/common/util/b1;)Ljava/lang/Object;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/lang/Long;

    .line 33
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 36
    move-result-wide v0

    .line 37
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->l:J

    .line 39
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->d:Landroidx/media3/common/util/b1;

    .line 41
    invoke-virtual {v0}, Landroidx/media3/common/util/b1;->l()I

    .line 44
    move-result v0

    .line 45
    if-lez v0, :cond_1

    .line 47
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->d:Landroidx/media3/common/util/b1;

    .line 49
    invoke-static {v0}, Landroidx/media3/exoplayer/video/f0;->c(Landroidx/media3/common/util/b1;)Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroidx/media3/common/b5;

    .line 55
    iget-object v1, p0, Landroidx/media3/exoplayer/video/f0;->d:Landroidx/media3/common/util/b1;

    .line 57
    const-wide/16 v2, 0x0

    .line 59
    invoke-virtual {v1, v2, v3, v0}, Landroidx/media3/common/util/b1;->a(JLjava/lang/Object;)V

    .line 62
    :cond_1
    return-void
.end method

.method public d()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->j:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-eqz v2, :cond_0

    .line 12
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/f0;->i:J

    .line 14
    cmp-long v0, v2, v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public g(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/util/e0;->a(J)V

    .line 6
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 8
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/f0;->j:J

    .line 15
    return-void
.end method

.method public h(IJ)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/e0;->f()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->b:Landroidx/media3/exoplayer/video/v;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/v;->k(I)V

    .line 14
    iput-wide p2, p0, Landroidx/media3/exoplayer/video/f0;->l:J

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/f0;->e:Landroidx/media3/common/util/b1;

    .line 19
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 21
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    cmp-long v2, v0, v2

    .line 28
    if-nez v2, :cond_1

    .line 30
    const-wide/high16 v0, -0x4000000000000000L    # -2.0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-wide/16 v2, 0x1

    .line 35
    add-long/2addr v0, v2

    .line 36
    :goto_0
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, v0, v1, p2}, Landroidx/media3/common/util/b1;->a(JLjava/lang/Object;)V

    .line 43
    return-void
.end method

.method public i(II)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->d:Landroidx/media3/common/util/b1;

    .line 3
    iget-wide v1, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 5
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    cmp-long v3, v1, v3

    .line 12
    if-nez v3, :cond_0

    .line 14
    const-wide/16 v1, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/16 v3, 0x1

    .line 19
    add-long/2addr v1, v3

    .line 20
    :goto_0
    new-instance v3, Landroidx/media3/common/b5;

    .line 22
    invoke-direct {v3, p1, p2}, Landroidx/media3/common/b5;-><init>(II)V

    .line 25
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/common/util/b1;->a(JLjava/lang/Object;)V

    .line 28
    return-void
.end method

.method public j(JJ)V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/e0;->f()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_7

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->f:Landroidx/media3/common/util/e0;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/util/e0;->e()J

    .line 14
    move-result-wide v2

    .line 15
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/video/f0;->e(J)Z

    .line 18
    move-result v0

    .line 19
    const/4 v13, 0x2

    .line 20
    if-eqz v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f0;->b:Landroidx/media3/exoplayer/video/v;

    .line 24
    invoke-virtual {v0, v13}, Landroidx/media3/exoplayer/video/v;->k(I)V

    .line 27
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/video/f0;->b:Landroidx/media3/exoplayer/video/v;

    .line 29
    iget-wide v8, p0, Landroidx/media3/exoplayer/video/f0;->l:J

    .line 31
    iget-object v12, p0, Landroidx/media3/exoplayer/video/f0;->c:Landroidx/media3/exoplayer/video/v$b;

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    move-wide v4, p1

    .line 36
    move-wide/from16 v6, p3

    .line 38
    invoke-virtual/range {v1 .. v12}, Landroidx/media3/exoplayer/video/v;->d(JJJJZZLandroidx/media3/exoplayer/video/v$b;)I

    .line 41
    move-result v0

    .line 42
    const/4 v1, 0x4

    .line 43
    const/4 v4, 0x5

    .line 44
    if-eq v0, v4, :cond_1

    .line 46
    if-eq v0, v1, :cond_1

    .line 48
    iget-object v5, p0, Landroidx/media3/exoplayer/video/f0;->g:Landroidx/media3/exoplayer/video/w;

    .line 50
    iget-object v6, p0, Landroidx/media3/exoplayer/video/f0;->c:Landroidx/media3/exoplayer/video/v$b;

    .line 52
    invoke-virtual {v6}, Landroidx/media3/exoplayer/video/v$b;->f()J

    .line 55
    move-result-wide v6

    .line 56
    invoke-virtual {v5, v2, v3, v6, v7}, Landroidx/media3/exoplayer/video/w;->b(JJ)V

    .line 59
    :cond_1
    const/4 v5, 0x1

    .line 60
    if-eqz v0, :cond_5

    .line 62
    if-eq v0, v5, :cond_5

    .line 64
    if-eq v0, v13, :cond_4

    .line 66
    const/4 v5, 0x3

    .line 67
    if-eq v0, v5, :cond_4

    .line 69
    if-eq v0, v1, :cond_3

    .line 71
    if-ne v0, v4, :cond_2

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 76
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 79
    move-result-object v0

    .line 80
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    throw v1

    .line 84
    :cond_3
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/f0;->i:J

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/f0;->i:J

    .line 89
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/f0;->a()V

    .line 92
    goto :goto_0

    .line 93
    :cond_5
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/f0;->i:J

    .line 95
    if-nez v0, :cond_6

    .line 97
    goto :goto_1

    .line 98
    :cond_6
    const/4 v5, 0x0

    .line 99
    :goto_1
    invoke-direct {p0, v5}, Landroidx/media3/exoplayer/video/f0;->k(Z)V

    .line 102
    goto :goto_0

    .line 103
    :cond_7
    :goto_2
    return-void
.end method

.method public l()V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-nez v0, :cond_0

    .line 12
    const-wide/high16 v0, -0x8000000000000000L

    .line 14
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 16
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->i:J

    .line 18
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->h:J

    .line 20
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/f0;->j:J

    .line 22
    return-void
.end method
