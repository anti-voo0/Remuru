.class public final Landroidx/media3/common/audio/d0;
.super Ljava/lang/Object;
.source "SpeedChangingAudioProcessor.java"

# interfaces
.implements Landroidx/media3/common/audio/AudioProcessor;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final b:Ljava/lang/Object;

.field private final c:Landroidx/media3/common/audio/e0;

.field private final d:Landroidx/media3/common/audio/f0;

.field private final e:Landroidx/media3/common/util/e0;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private final f:Ljava/util/Queue;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Landroidx/media3/common/util/d1;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Z

.field private final h:Landroidx/media3/common/util/w0$a;

.field private i:F

.field private j:J

.field private k:Z

.field private l:Landroidx/media3/common/audio/AudioProcessor$a;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private m:Landroidx/media3/common/audio/AudioProcessor$a;

.field private n:Landroidx/media3/common/audio/AudioProcessor$a;

.field private o:Z


# direct methods
.method public constructor <init>(Landroidx/media3/common/audio/e0;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroidx/media3/common/audio/d0;-><init>(Landroidx/media3/common/audio/e0;Z)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/audio/e0;Z)V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    iput-object v0, p0, Landroidx/media3/common/audio/d0;->m:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 4
    iput-object v0, p0, Landroidx/media3/common/audio/d0;->n:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 5
    iput-object v0, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 6
    iput-object p1, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 7
    new-instance v0, Landroidx/media3/common/util/w0$a;

    invoke-direct {v0, p1}, Landroidx/media3/common/util/w0$a;-><init>(Landroidx/media3/common/audio/e0;)V

    iput-object v0, p0, Landroidx/media3/common/audio/d0;->h:Landroidx/media3/common/util/w0$a;

    .line 8
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/common/audio/d0;->b:Ljava/lang/Object;

    .line 9
    new-instance v0, Landroidx/media3/common/audio/f0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Landroidx/media3/common/audio/f0;-><init>(Ljava/lang/Object;Z)V

    iput-object v0, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 10
    new-instance p1, Landroidx/media3/common/util/e0;

    invoke-direct {p1}, Landroidx/media3/common/util/e0;-><init>()V

    iput-object p1, p0, Landroidx/media3/common/audio/d0;->e:Landroidx/media3/common/util/e0;

    .line 11
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Landroidx/media3/common/audio/d0;->f:Ljava/util/Queue;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 12
    iput p1, p0, Landroidx/media3/common/audio/d0;->i:F

    .line 13
    iput-boolean p2, p0, Landroidx/media3/common/audio/d0;->g:Z

    return-void
.end method

.method private static a(Landroidx/media3/common/audio/e0;IJ)J
    .locals 7

    .prologue
    .line 1
    int-to-long v2, p1

    .line 2
    const-wide/32 v4, 0xf4240

    .line 5
    sget-object v6, Ljava/math/RoundingMode;->HALF_EVEN:Ljava/math/RoundingMode;

    .line 7
    move-wide v0, p2

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 11
    move-result-wide p2

    .line 12
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/common/audio/d0;->k(Landroidx/media3/common/audio/e0;IJ)J

    .line 15
    move-result-wide p2

    .line 16
    invoke-static {p2, p3, p1}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 19
    move-result-wide p0

    .line 20
    return-wide p0
.end method

.method static i(Landroidx/media3/common/audio/e0;IJ)J
    .locals 12
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param
    .param p2    # J
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v1, 0x0

    .line 2
    const/4 v2, 0x1

    .line 3
    if-lez p1, :cond_0

    .line 5
    move v3, v2

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v3, v1

    .line 8
    :goto_0
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 11
    const-wide/16 v6, 0x0

    .line 13
    cmp-long v3, p2, v6

    .line 15
    if-ltz v3, :cond_1

    .line 17
    move v1, v2

    .line 18
    :cond_1
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    move-wide v8, p2

    .line 22
    move-wide v10, v6

    .line 23
    :goto_1
    cmp-long v1, v8, v6

    .line 25
    if-lez v1, :cond_2

    .line 27
    invoke-static {p0, v10, v11, p1}, Landroidx/media3/common/util/w0;->b(Landroidx/media3/common/audio/e0;JI)J

    .line 30
    invoke-static {p0, v10, v11, p1}, Landroidx/media3/common/util/w0;->c(Landroidx/media3/common/audio/e0;JI)F

    .line 33
    const-wide/16 v1, -0x1

    .line 35
    sub-long v4, v1, v10

    .line 37
    const/high16 v2, 0x3f800000    # 1.0f

    .line 39
    move v1, p1

    .line 40
    move v3, v2

    .line 41
    move v0, p1

    .line 42
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/audio/b0;->p(IIFFJ)J

    .line 45
    move v1, p1

    .line 46
    move v3, v2

    .line 47
    move v0, p1

    .line 48
    move-wide v4, v8

    .line 49
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/audio/b0;->q(IIFFJ)J

    .line 52
    move-result-wide v1

    .line 53
    add-long/2addr v10, v1

    .line 54
    move-wide v8, v6

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    return-wide v10
.end method

.method public static k(Landroidx/media3/common/audio/e0;IJ)J
    .locals 11
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param
    .param p2    # J
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p0, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 11
    if-lez p1, :cond_1

    .line 13
    move v2, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move v2, v0

    .line 16
    :goto_1
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 19
    const-wide/16 v2, 0x0

    .line 21
    cmp-long v4, p2, v2

    .line 23
    if-ltz v4, :cond_2

    .line 25
    move v0, v1

    .line 26
    :cond_2
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 29
    move-wide v0, v2

    .line 30
    :goto_2
    cmp-long v4, v2, p2

    .line 32
    if-gez v4, :cond_3

    .line 34
    invoke-static {p0, v2, v3, p1}, Landroidx/media3/common/util/w0;->b(Landroidx/media3/common/audio/e0;JI)J

    .line 37
    invoke-static {p0, v2, v3, p1}, Landroidx/media3/common/util/w0;->c(Landroidx/media3/common/audio/e0;JI)F

    .line 40
    const/high16 v7, 0x3f800000    # 1.0f

    .line 42
    sub-long v9, p2, v2

    .line 44
    move v6, p1

    .line 45
    move v8, v7

    .line 46
    move v5, p1

    .line 47
    invoke-static/range {v5 .. v10}, Landroidx/media3/common/audio/b0;->p(IIFFJ)J

    .line 50
    move-result-wide v2

    .line 51
    add-long/2addr v0, v2

    .line 52
    move-wide v2, p2

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    return-wide v0
.end method

.method private n()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->b:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 6
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 8
    const/4 v2, -0x1

    .line 9
    if-ne v1, v2, :cond_0

    .line 11
    monitor-exit v0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->f:Ljava/util/Queue;

    .line 17
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->e:Landroidx/media3/common/util/e0;

    .line 25
    invoke-virtual {v1}, Landroidx/media3/common/util/e0;->g()J

    .line 28
    move-result-wide v1

    .line 29
    iget-object v3, p0, Landroidx/media3/common/audio/d0;->f:Ljava/util/Queue;

    .line 31
    invoke-interface {v3}, Ljava/util/Queue;->remove()Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroidx/media3/common/util/d1;

    .line 37
    iget-object v4, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 39
    iget-object v5, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 41
    iget v5, v5, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 43
    invoke-static {v4, v5, v1, v2}, Landroidx/media3/common/audio/d0;->a(Landroidx/media3/common/audio/e0;IJ)J

    .line 46
    move-result-wide v1

    .line 47
    invoke-interface {v3, v1, v2}, Landroidx/media3/common/util/d1;->a(J)V

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    monitor-exit v0

    .line 52
    return-void

    .line 53
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v1
.end method

.method private o(Z)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const/high16 p1, 0x3f800000    # 1.0f

    .line 5
    iput p1, p0, Landroidx/media3/common/audio/d0;->i:F

    .line 7
    :cond_0
    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Landroidx/media3/common/audio/d0;->j:J

    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Landroidx/media3/common/audio/d0;->k:Z

    .line 14
    return-void
.end method

.method private p(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/d0;->i:F

    .line 3
    cmpl-float v0, p1, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Landroidx/media3/common/audio/d0;->i:F

    .line 9
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/media3/common/audio/f0;->m(F)V

    .line 14
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/media3/common/audio/f0;->l(F)V

    .line 19
    iget-object p1, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 21
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor$b;->b:Landroidx/media3/common/audio/AudioProcessor$b;

    .line 23
    invoke-virtual {p1, v0}, Landroidx/media3/common/audio/f0;->f(Landroidx/media3/common/audio/AudioProcessor$b;)V

    .line 26
    const/4 p1, 0x0

    .line 27
    iput-boolean p1, p0, Landroidx/media3/common/audio/d0;->k:Z

    .line 29
    :cond_0
    return-void
.end method


# virtual methods
.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/d0;->o:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/common/audio/f0;->b()Z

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

.method public c(Ljava/nio/ByteBuffer;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->b:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 9
    iget-wide v2, p0, Landroidx/media3/common/audio/d0;->j:J

    .line 11
    iget v4, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 13
    invoke-static {v0, v2, v3, v4}, Landroidx/media3/common/util/w0;->c(Landroidx/media3/common/audio/e0;JI)F

    .line 16
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 18
    iget-wide v2, p0, Landroidx/media3/common/audio/d0;->j:J

    .line 20
    iget v4, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 22
    invoke-static {v0, v2, v3, v4}, Landroidx/media3/common/util/w0;->b(Landroidx/media3/common/audio/e0;JI)J

    .line 25
    const/high16 v0, 0x3f800000    # 1.0f

    .line 27
    invoke-direct {p0, v0}, Landroidx/media3/common/audio/d0;->p(F)V

    .line 30
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 33
    move-result v0

    .line 34
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 37
    move-result v2

    .line 38
    int-to-long v2, v2

    .line 39
    iget-object v4, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 41
    invoke-virtual {v4, p1}, Landroidx/media3/common/audio/f0;->c(Ljava/nio/ByteBuffer;)V

    .line 44
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 47
    move-result v4

    .line 48
    int-to-long v4, v4

    .line 49
    sub-long/2addr v4, v2

    .line 50
    iget v2, v1, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 52
    int-to-long v2, v2

    .line 53
    rem-long v2, v4, v2

    .line 55
    const-wide/16 v6, 0x0

    .line 57
    cmp-long v2, v2, v6

    .line 59
    if-nez v2, :cond_0

    .line 61
    const/4 v2, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    const/4 v2, 0x0

    .line 64
    :goto_0
    const-string v3, "A frame was not queued completely."

    .line 66
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 69
    iget-wide v2, p0, Landroidx/media3/common/audio/d0;->j:J

    .line 71
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->d:I

    .line 73
    int-to-long v6, v1

    .line 74
    div-long/2addr v4, v6

    .line 75
    add-long/2addr v4, v2

    .line 76
    iput-wide v4, p0, Landroidx/media3/common/audio/d0;->j:J

    .line 78
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 81
    return-void

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw p1
.end method

.method public d()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/common/audio/d0;->o:Z

    .line 4
    iget-boolean v1, p0, Landroidx/media3/common/audio/d0;->k:Z

    .line 6
    if-nez v1, :cond_0

    .line 8
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 10
    invoke-virtual {v1}, Landroidx/media3/common/audio/f0;->d()V

    .line 13
    iput-boolean v0, p0, Landroidx/media3/common/audio/d0;->k:Z

    .line 15
    :cond_0
    return-void
.end method

.method public e()Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/audio/f0;->e()Ljava/nio/ByteBuffer;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(Landroidx/media3/common/audio/AudioProcessor$b;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/common/audio/d0;->o:Z

    .line 4
    invoke-direct {p0, v0}, Landroidx/media3/common/audio/d0;->o(Z)V

    .line 7
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->b:Ljava/lang/Object;

    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->m:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 12
    iput-object v1, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 14
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 16
    invoke-virtual {v1, p1}, Landroidx/media3/common/audio/f0;->f(Landroidx/media3/common/audio/AudioProcessor$b;)V

    .line 19
    invoke-direct {p0}, Landroidx/media3/common/audio/d0;->n()V

    .line 22
    iget-wide v1, p1, Landroidx/media3/common/audio/AudioProcessor$b;->a:J

    .line 24
    iget-boolean p1, p0, Landroidx/media3/common/audio/d0;->g:Z

    .line 26
    if-eqz p1, :cond_0

    .line 28
    iget-object p1, p0, Landroidx/media3/common/audio/d0;->h:Landroidx/media3/common/util/w0$a;

    .line 30
    invoke-virtual {p1, v1, v2}, Landroidx/media3/common/util/w0$a;->b(J)J

    .line 33
    move-result-wide v1

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    iget-object p1, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 39
    iget p1, p1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 41
    invoke-static {v1, v2, p1}, Landroidx/media3/common/util/r1;->R(JI)J

    .line 44
    move-result-wide v1

    .line 45
    iput-wide v1, p0, Landroidx/media3/common/audio/d0;->j:J

    .line 47
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    throw p1
.end method

.method public g(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/audio/d0;->m:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 3
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/media3/common/audio/f0;->g(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/audio/AudioProcessor$a;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/media3/common/audio/d0;->n:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 11
    return-object p1
.end method

.method public h(J)J
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/d0;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-wide p1

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 8
    invoke-static {v0, p1, p2}, Landroidx/media3/common/util/w0;->a(Landroidx/media3/common/audio/e0;J)J

    .line 11
    move-result-wide p1

    .line 12
    return-wide p1
.end method

.method public isActive()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->n:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 3
    sget-object v1, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/common/audio/AudioProcessor$a;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    xor-int/lit8 v0, v0, 0x1

    .line 11
    return v0
.end method

.method public j(J)J
    .locals 9

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->b:Ljava/lang/Object;

    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 6
    iget v0, v0, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 8
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    return-wide p1

    .line 13
    :cond_0
    int-to-long v4, v0

    .line 14
    const-wide/32 v6, 0xf4240

    .line 17
    sget-object v8, Ljava/math/RoundingMode;->HALF_EVEN:Ljava/math/RoundingMode;

    .line 19
    move-wide v2, p1

    .line 20
    invoke-static/range {v2 .. v8}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 23
    move-result-wide p1

    .line 24
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 26
    invoke-static {v1, v0, p1, p2}, Landroidx/media3/common/audio/d0;->i(Landroidx/media3/common/audio/e0;IJ)J

    .line 29
    move-result-wide p1

    .line 30
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 33
    move-result-wide p1

    .line 34
    return-wide p1

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    move-object p1, v0

    .line 37
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw p1
.end method

.method public l(JLandroidx/media3/common/util/d1;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->b:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 6
    iget v1, v1, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 8
    const/4 v2, -0x1

    .line 9
    if-ne v1, v2, :cond_0

    .line 11
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->e:Landroidx/media3/common/util/e0;

    .line 13
    invoke-virtual {v1, p1, p2}, Landroidx/media3/common/util/e0;->a(J)V

    .line 16
    iget-object p1, p0, Landroidx/media3/common/audio/d0;->f:Ljava/util/Queue;

    .line 18
    invoke-interface {p1, p3}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 21
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 28
    invoke-static {v0, v1, p1, p2}, Landroidx/media3/common/audio/d0;->a(Landroidx/media3/common/audio/e0;IJ)J

    .line 31
    move-result-wide p1

    .line 32
    invoke-interface {p3, p1, p2}, Landroidx/media3/common/util/d1;->a(J)V

    .line 35
    return-void

    .line 36
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw p1
.end method

.method public m()Landroidx/media3/common/audio/e0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->c:Landroidx/media3/common/audio/e0;

    .line 3
    return-object v0
.end method

.method public reset()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor$b;->b:Landroidx/media3/common/audio/AudioProcessor$b;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/audio/d0;->f(Landroidx/media3/common/audio/AudioProcessor$b;)V

    .line 6
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor$a;->e:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 8
    iput-object v0, p0, Landroidx/media3/common/audio/d0;->m:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 10
    iput-object v0, p0, Landroidx/media3/common/audio/d0;->n:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 12
    iget-object v1, p0, Landroidx/media3/common/audio/d0;->b:Ljava/lang/Object;

    .line 14
    monitor-enter v1

    .line 15
    :try_start_0
    iput-object v0, p0, Landroidx/media3/common/audio/d0;->l:Landroidx/media3/common/audio/AudioProcessor$a;

    .line 17
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->e:Landroidx/media3/common/util/e0;

    .line 19
    invoke-virtual {v0}, Landroidx/media3/common/util/e0;->c()V

    .line 22
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->f:Ljava/util/Queue;

    .line 24
    invoke-interface {v0}, Ljava/util/Collection;->clear()V

    .line 27
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-direct {p0, v0}, Landroidx/media3/common/audio/d0;->o(Z)V

    .line 32
    iget-object v0, p0, Landroidx/media3/common/audio/d0;->d:Landroidx/media3/common/audio/f0;

    .line 34
    invoke-virtual {v0}, Landroidx/media3/common/audio/f0;->reset()V

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw v0
.end method
