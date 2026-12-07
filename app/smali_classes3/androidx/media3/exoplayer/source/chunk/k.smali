.class public Landroidx/media3/exoplayer/source/chunk/k;
.super Landroidx/media3/exoplayer/source/chunk/a;
.source "ContainerMediaChunk.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final o:I

.field private final p:J

.field private final q:Landroidx/media3/exoplayer/source/chunk/g;

.field private r:J

.field private volatile s:Z

.field private t:Z


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJJJIJLandroidx/media3/exoplayer/source/chunk/g;)V
    .locals 0
    .param p5    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct/range {p0 .. p15}, Landroidx/media3/exoplayer/source/chunk/a;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJJJ)V

    .line 4
    move/from16 p1, p16

    .line 6
    iput p1, p0, Landroidx/media3/exoplayer/source/chunk/k;->o:I

    .line 8
    move-wide/from16 p1, p17

    .line 10
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/chunk/k;->p:J

    .line 12
    move-object/from16 p1, p19

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/k;->q:Landroidx/media3/exoplayer/source/chunk/g;

    .line 16
    return-void
.end method

.method private o(Landroidx/media3/exoplayer/source/chunk/c;)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 3
    iget-object v0, v0, Landroidx/media3/common/m0;->o:Ljava/lang/String;

    .line 5
    invoke-static {v0}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 14
    iget v1, v0, Landroidx/media3/common/m0;->O:I

    .line 16
    const/4 v2, 0x1

    .line 17
    if-gt v1, v2, :cond_1

    .line 19
    iget v3, v0, Landroidx/media3/common/m0;->P:I

    .line 21
    if-le v3, v2, :cond_3

    .line 23
    :cond_1
    const/4 v3, -0x1

    .line 24
    if-eq v1, v3, :cond_3

    .line 26
    iget v0, v0, Landroidx/media3/common/m0;->P:I

    .line 28
    if-ne v0, v3, :cond_2

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 v0, 0x4

    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {p1, v1, v0}, Landroidx/media3/exoplayer/source/chunk/c;->b(II)Landroidx/media3/extractor/a1;

    .line 36
    move-result-object v3

    .line 37
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 39
    iget v0, p1, Landroidx/media3/common/m0;->O:I

    .line 41
    iget p1, p1, Landroidx/media3/common/m0;->P:I

    .line 43
    mul-int/2addr v0, p1

    .line 44
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 46
    iget-wide v6, p0, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 48
    sub-long/2addr v4, v6

    .line 49
    int-to-long v6, v0

    .line 50
    div-long v10, v4, v6

    .line 52
    :goto_0
    if-ge v2, v0, :cond_3

    .line 54
    int-to-long v4, v2

    .line 55
    mul-long/2addr v4, v10

    .line 56
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 58
    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    .line 61
    invoke-interface {v3, p1, v1}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 64
    const/4 v8, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    invoke-interface/range {v3 .. v9}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 71
    add-int/lit8 v2, v2, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/a;->j()Landroidx/media3/exoplayer/source/chunk/c;

    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/chunk/k;->r:J

    .line 7
    const-wide/16 v3, 0x0

    .line 9
    cmp-long v1, v1, v3

    .line 11
    if-nez v1, :cond_2

    .line 13
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/chunk/k;->p:J

    .line 15
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/chunk/c;->c(J)V

    .line 18
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/k;->q:Landroidx/media3/exoplayer/source/chunk/g;

    .line 20
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/chunk/k;->m(Landroidx/media3/exoplayer/source/chunk/c;)Landroidx/media3/exoplayer/source/chunk/g$b;

    .line 23
    move-result-object v4

    .line 24
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/chunk/a;->k:J

    .line 26
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 31
    cmp-long v7, v1, v5

    .line 33
    if-nez v7, :cond_0

    .line 35
    move-wide v1, v5

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-wide v7, p0, Landroidx/media3/exoplayer/source/chunk/k;->p:J

    .line 39
    sub-long/2addr v1, v7

    .line 40
    :goto_0
    iget-wide v7, p0, Landroidx/media3/exoplayer/source/chunk/a;->l:J

    .line 42
    cmp-long v9, v7, v5

    .line 44
    if-nez v9, :cond_1

    .line 46
    :goto_1
    move-wide v7, v5

    .line 47
    move-wide v5, v1

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/chunk/k;->p:J

    .line 51
    sub-long v5, v7, v5

    .line 53
    goto :goto_1

    .line 54
    :goto_2
    invoke-interface/range {v3 .. v8}, Landroidx/media3/exoplayer/source/chunk/g;->d(Landroidx/media3/exoplayer/source/chunk/g$b;JJ)V

    .line 57
    :cond_2
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 59
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/chunk/k;->r:J

    .line 61
    invoke-virtual {v1, v2, v3}, Landroidx/media3/datasource/v;->e(J)Landroidx/media3/datasource/v;

    .line 64
    move-result-object v1

    .line 65
    new-instance v2, Landroidx/media3/extractor/k;

    .line 67
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 69
    iget-wide v4, v1, Landroidx/media3/datasource/v;->g:J

    .line 71
    invoke-virtual {v3, v1}, Landroidx/media3/datasource/k1;->a(Landroidx/media3/datasource/v;)J

    .line 74
    move-result-wide v6

    .line 75
    invoke-direct/range {v2 .. v7}, Landroidx/media3/extractor/k;-><init>(Landroidx/media3/common/b0;JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 78
    :goto_3
    :try_start_1
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/chunk/k;->s:Z

    .line 80
    if-nez v1, :cond_3

    .line 82
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/k;->q:Landroidx/media3/exoplayer/source/chunk/g;

    .line 84
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/source/chunk/g;->a(Landroidx/media3/extractor/t;)Z

    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_3

    .line 90
    goto :goto_3

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    goto :goto_4

    .line 93
    :cond_3
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/chunk/k;->o(Landroidx/media3/exoplayer/source/chunk/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    :try_start_2
    invoke-virtual {v2}, Landroidx/media3/extractor/k;->getPosition()J

    .line 99
    move-result-wide v0

    .line 100
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 102
    iget-wide v2, v2, Landroidx/media3/datasource/v;->g:J

    .line 104
    sub-long/2addr v0, v2

    .line 105
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/k;->r:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 107
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 109
    invoke-static {v0}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 112
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/k;->s:Z

    .line 114
    xor-int/lit8 v0, v0, 0x1

    .line 116
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/k;->t:Z

    .line 118
    return-void

    .line 119
    :catchall_1
    move-exception v0

    .line 120
    goto :goto_5

    .line 121
    :goto_4
    :try_start_3
    invoke-virtual {v2}, Landroidx/media3/extractor/k;->getPosition()J

    .line 124
    move-result-wide v1

    .line 125
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 127
    iget-wide v3, v3, Landroidx/media3/datasource/v;->g:J

    .line 129
    sub-long/2addr v1, v3

    .line 130
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/chunk/k;->r:J

    .line 132
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 133
    :goto_5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 135
    invoke-static {v1}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 138
    throw v0
.end method

.method public final c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/k;->s:Z

    .line 4
    return-void
.end method

.method public g()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/n;->j:J

    .line 3
    iget v2, p0, Landroidx/media3/exoplayer/source/chunk/k;->o:I

    .line 5
    int-to-long v2, v2

    .line 6
    add-long/2addr v0, v2

    .line 7
    return-wide v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/k;->t:Z

    .line 3
    return v0
.end method

.method public final l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/k;->r:J

    .line 3
    return-wide v0
.end method

.method protected m(Landroidx/media3/exoplayer/source/chunk/c;)Landroidx/media3/exoplayer/source/chunk/g$b;
    .locals 0

    .prologue
    .line 1
    return-object p1
.end method

.method public final n()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/k;->s:Z

    .line 3
    return v0
.end method

.method protected p()V
    .locals 0
    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    return-void
.end method
