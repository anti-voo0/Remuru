.class public final Landroidx/media3/exoplayer/source/k1;
.super Landroidx/media3/exoplayer/source/a;
.source "ProgressiveMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/j1$d;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/k1$c;,
        Landroidx/media3/exoplayer/source/k1$b;
    }
.end annotation


# static fields
.field public static final y:I = 0x100000


# instance fields
.field private final h:Landroidx/media3/datasource/o$a;

.field private final i:Landroidx/media3/exoplayer/source/e1$a;

.field private final j:Landroidx/media3/exoplayer/drm/r;

.field private final k:Landroidx/media3/exoplayer/upstream/m;

.field private final l:I

.field private final m:Z

.field private final n:I

.field private final o:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final p:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;"
        }
    .end annotation
.end field

.field private q:Z

.field private r:J

.field private s:Z

.field private t:Z

.field private u:Z

.field private v:Landroidx/media3/datasource/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:Landroidx/media3/common/z0;
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation
.end field

.field private x:Landroidx/media3/exoplayer/source/k1$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/upstream/m;IZILandroidx/media3/common/m0;Lcom/google/common/base/s0;)V
    .locals 0
    .param p9    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p10    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/datasource/o$a;",
            "Landroidx/media3/exoplayer/source/e1$a;",
            "Landroidx/media3/exoplayer/drm/r;",
            "Landroidx/media3/exoplayer/upstream/m;",
            "IZI",
            "Landroidx/media3/common/m0;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1;->w:Landroidx/media3/common/z0;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/source/k1;->h:Landroidx/media3/datasource/o$a;

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/source/k1;->i:Landroidx/media3/exoplayer/source/e1$a;

    .line 6
    iput-object p4, p0, Landroidx/media3/exoplayer/source/k1;->j:Landroidx/media3/exoplayer/drm/r;

    .line 7
    iput-object p5, p0, Landroidx/media3/exoplayer/source/k1;->k:Landroidx/media3/exoplayer/upstream/m;

    .line 8
    iput p6, p0, Landroidx/media3/exoplayer/source/k1;->l:I

    .line 9
    iput-boolean p7, p0, Landroidx/media3/exoplayer/source/k1;->m:Z

    .line 10
    iput-object p9, p0, Landroidx/media3/exoplayer/source/k1;->o:Landroidx/media3/common/m0;

    .line 11
    iput p8, p0, Landroidx/media3/exoplayer/source/k1;->n:I

    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/k1;->q:Z

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/k1;->r:J

    .line 14
    iput-object p10, p0, Landroidx/media3/exoplayer/source/k1;->p:Lcom/google/common/base/s0;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/upstream/m;IZILandroidx/media3/common/m0;Lcom/google/common/base/s0;Landroidx/media3/exoplayer/source/k1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p10}, Landroidx/media3/exoplayer/source/k1;-><init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/source/e1$a;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/upstream/m;IZILandroidx/media3/common/m0;Lcom/google/common/base/s0;)V

    return-void
.end method

.method private w0()Landroidx/media3/common/z0$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/k1;->b()Landroidx/media3/common/z0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    return-object v0
.end method

.method private x0()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/u1;

    .line 3
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/k1;->r:J

    .line 5
    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/k1;->s:Z

    .line 7
    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/k1;->t:Z

    .line 9
    const/4 v6, 0x0

    .line 10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/k1;->b()Landroidx/media3/common/z0;

    .line 13
    move-result-object v7

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/source/u1;-><init>(JZZZLjava/lang/Object;Landroidx/media3/common/z0;)V

    .line 18
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/k1;->q:Z

    .line 20
    if-eqz v1, :cond_0

    .line 22
    new-instance v1, Landroidx/media3/exoplayer/source/k1$a;

    .line 24
    invoke-direct {v1, p0, v0}, Landroidx/media3/exoplayer/source/k1$a;-><init>(Landroidx/media3/exoplayer/source/k1;Landroidx/media3/common/o4;)V

    .line 27
    move-object v0, v1

    .line 28
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 31
    return-void
.end method


# virtual methods
.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v8, p0

    .line 3
    iget-object v0, v8, Landroidx/media3/exoplayer/source/k1;->h:Landroidx/media3/datasource/o$a;

    .line 5
    invoke-interface {v0}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 8
    move-result-object v2

    .line 9
    iget-object v0, v8, Landroidx/media3/exoplayer/source/k1;->v:Landroidx/media3/datasource/m1;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v2, v0}, Landroidx/media3/datasource/o;->k(Landroidx/media3/datasource/m1;)V

    .line 16
    :cond_0
    invoke-direct {v8}, Landroidx/media3/exoplayer/source/k1;->w0()Landroidx/media3/common/z0$h;

    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Landroidx/media3/exoplayer/source/j1;

    .line 22
    move-object v3, v1

    .line 23
    iget-object v1, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 25
    iget-object v4, v8, Landroidx/media3/exoplayer/source/k1;->i:Landroidx/media3/exoplayer/source/e1$a;

    .line 27
    invoke-virtual {v8}, Landroidx/media3/exoplayer/source/a;->f0()Landroidx/media3/exoplayer/analytics/j4;

    .line 30
    move-result-object v5

    .line 31
    invoke-interface {v4, v5}, Landroidx/media3/exoplayer/source/e1$a;->a(Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/source/e1;

    .line 34
    move-result-object v4

    .line 35
    move-object v5, v3

    .line 36
    move-object v3, v4

    .line 37
    iget-object v4, v8, Landroidx/media3/exoplayer/source/k1;->j:Landroidx/media3/exoplayer/drm/r;

    .line 39
    move-object v6, v5

    .line 40
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/source/a;->U(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/drm/q$a;

    .line 43
    move-result-object v5

    .line 44
    move-object v7, v6

    .line 45
    iget-object v6, v8, Landroidx/media3/exoplayer/source/k1;->k:Landroidx/media3/exoplayer/upstream/m;

    .line 47
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/source/a;->a0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 50
    move-result-object v9

    .line 51
    iget-object v10, v0, Landroidx/media3/common/z0$h;->f:Ljava/lang/String;

    .line 53
    iget v11, v8, Landroidx/media3/exoplayer/source/k1;->l:I

    .line 55
    iget-boolean v12, v8, Landroidx/media3/exoplayer/source/k1;->m:Z

    .line 57
    iget v13, v8, Landroidx/media3/exoplayer/source/k1;->n:I

    .line 59
    iget-object v14, v8, Landroidx/media3/exoplayer/source/k1;->o:Landroidx/media3/common/m0;

    .line 61
    move-object v15, v1

    .line 62
    iget-wide v0, v0, Landroidx/media3/common/z0$h;->j:J

    .line 64
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 67
    move-result-wide v0

    .line 68
    move-wide/from16 p3, v0

    .line 70
    iget-object v0, v8, Landroidx/media3/exoplayer/source/k1;->p:Lcom/google/common/base/s0;

    .line 72
    if-eqz v0, :cond_1

    .line 74
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroidx/media3/exoplayer/util/c;

    .line 80
    :goto_0
    move-object/from16 v17, v0

    .line 82
    move-object v0, v7

    .line 83
    move-object v7, v9

    .line 84
    move-object v1, v15

    .line 85
    move-object/from16 v9, p2

    .line 87
    move-wide/from16 v15, p3

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    const/4 v0, 0x0

    .line 91
    goto :goto_0

    .line 92
    :goto_1
    invoke-direct/range {v0 .. v17}, Landroidx/media3/exoplayer/source/j1;-><init>(Landroid/net/Uri;Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/source/e1;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/j1$d;Landroidx/media3/exoplayer/upstream/b;Ljava/lang/String;IZILandroidx/media3/common/m0;JLandroidx/media3/exoplayer/util/c;)V

    .line 95
    return-object v0
.end method

.method public J(JLandroidx/media3/extractor/s0;Z)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/k1;->u:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p3}, Landroidx/media3/extractor/s0;->g()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p3}, Landroidx/media3/extractor/s0;->g()Z

    .line 15
    move-result v0

    .line 16
    xor-int/lit8 v0, v0, 0x1

    .line 18
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/k1;->u:Z

    .line 20
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    cmp-long v0, p1, v0

    .line 27
    if-nez v0, :cond_1

    .line 29
    iget-wide p1, p0, Landroidx/media3/exoplayer/source/k1;->r:J

    .line 31
    :cond_1
    invoke-interface {p3}, Landroidx/media3/extractor/s0;->d()Z

    .line 34
    move-result v0

    .line 35
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/k1;->q:Z

    .line 37
    if-nez v1, :cond_2

    .line 39
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/k1;->r:J

    .line 41
    cmp-long v1, v1, p1

    .line 43
    if-nez v1, :cond_2

    .line 45
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/k1;->s:Z

    .line 47
    if-ne v1, v0, :cond_2

    .line 49
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/k1;->t:Z

    .line 51
    if-ne v1, p4, :cond_2

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/k1;->r:J

    .line 56
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/k1;->s:Z

    .line 58
    iput-boolean p4, p0, Landroidx/media3/exoplayer/source/k1;->t:Z

    .line 60
    const/4 p1, 0x0

    .line 61
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/k1;->q:Z

    .line 63
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/k1;->x0()V

    .line 66
    iget-object p1, p0, Landroidx/media3/exoplayer/source/k1;->x:Landroidx/media3/exoplayer/source/k1$c;

    .line 68
    if-eqz p1, :cond_3

    .line 70
    invoke-interface {p1, p0, p3}, Landroidx/media3/exoplayer/source/k1$c;->a(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/extractor/s0;)V

    .line 73
    :cond_3
    :goto_0
    return-void
.end method

.method public declared-synchronized M(Landroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1;->w:Landroidx/media3/common/z0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/k1;->w0()Landroidx/media3/common/z0$h;

    .line 4
    move-result-object v0

    .line 5
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object v1, p1, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 11
    iget-object v2, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 13
    invoke-virtual {v1, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget-wide v1, p1, Landroidx/media3/common/z0$h;->j:J

    .line 21
    iget-wide v3, v0, Landroidx/media3/common/z0$h;->j:J

    .line 23
    cmp-long v1, v1, v3

    .line 25
    if-nez v1, :cond_0

    .line 27
    iget-object p1, p1, Landroidx/media3/common/z0$h;->f:Ljava/lang/String;

    .line 29
    iget-object v0, v0, Landroidx/media3/common/z0$h;->f:Ljava/lang/String;

    .line 31
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method public declared-synchronized b()Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/k1;->w:Landroidx/media3/common/z0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method protected o0(Landroidx/media3/datasource/m1;)V
    .locals 2
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1;->v:Landroidx/media3/datasource/m1;

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/k1;->j:Landroidx/media3/exoplayer/drm/r;

    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->f0()Landroidx/media3/exoplayer/analytics/j4;

    .line 15
    move-result-object v1

    .line 16
    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/r;->b(Landroid/os/Looper;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 19
    iget-object p1, p0, Landroidx/media3/exoplayer/source/k1;->j:Landroidx/media3/exoplayer/drm/r;

    .line 21
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/r;->prepare()V

    .line 24
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/k1;->x0()V

    .line 27
    return-void
.end method

.method protected q0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/k1;->j:Landroidx/media3/exoplayer/drm/r;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/r;->release()V

    .line 6
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/j1;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/j1;->j0()V

    .line 6
    return-void
.end method

.method public v()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public v0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/source/k1;->x:Landroidx/media3/exoplayer/source/k1$c;

    .line 4
    return-void
.end method

.method public y0(Landroidx/media3/exoplayer/source/k1$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k1;->x:Landroidx/media3/exoplayer/source/k1$c;

    .line 3
    return-void
.end method
