.class public final Landroidx/media3/exoplayer/source/chunk/s;
.super Landroidx/media3/exoplayer/source/chunk/a;
.source "SingleSampleMediaChunk.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final o:I

.field private final p:Landroidx/media3/common/m0;

.field private q:J

.field private r:Z


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJILandroidx/media3/common/m0;)V
    .locals 16
    .param p5    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    move-object/from16 v0, p0

    .line 13
    move-object/from16 v1, p1

    .line 15
    move-object/from16 v2, p2

    .line 17
    move-object/from16 v3, p3

    .line 19
    move/from16 v4, p4

    .line 21
    move-object/from16 v5, p5

    .line 23
    move-wide/from16 v6, p6

    .line 25
    move-wide/from16 v8, p8

    .line 27
    move-wide/from16 v14, p10

    .line 29
    invoke-direct/range {v0 .. v15}, Landroidx/media3/exoplayer/source/chunk/a;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJJJ)V

    .line 32
    move/from16 v1, p12

    .line 34
    iput v1, v0, Landroidx/media3/exoplayer/source/chunk/s;->o:I

    .line 36
    move-object/from16 v1, p13

    .line 38
    iput-object v1, v0, Landroidx/media3/exoplayer/source/chunk/s;->p:Landroidx/media3/common/m0;

    .line 40
    return-void
.end method


# virtual methods
.method public a()V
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
    const-wide/16 v1, 0x0

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/chunk/c;->c(J)V

    .line 10
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/s;->o:I

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v2, v1}, Landroidx/media3/exoplayer/source/chunk/c;->b(II)Landroidx/media3/extractor/a1;

    .line 16
    move-result-object v3

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/s;->p:Landroidx/media3/common/m0;

    .line 19
    invoke-interface {v3, v0}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 22
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 24
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/chunk/s;->q:J

    .line 26
    invoke-virtual {v0, v4, v5}, Landroidx/media3/datasource/v;->e(J)Landroidx/media3/datasource/v;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 32
    invoke-virtual {v1, v0}, Landroidx/media3/datasource/k1;->a(Landroidx/media3/datasource/v;)J

    .line 35
    move-result-wide v0

    .line 36
    const-wide/16 v4, -0x1

    .line 38
    cmp-long v4, v0, v4

    .line 40
    if-eqz v4, :cond_0

    .line 42
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/chunk/s;->q:J

    .line 44
    add-long/2addr v0, v4

    .line 45
    :cond_0
    move-wide v8, v0

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_2

    .line 49
    :goto_0
    new-instance v4, Landroidx/media3/extractor/k;

    .line 51
    iget-object v5, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 53
    iget-wide v6, p0, Landroidx/media3/exoplayer/source/chunk/s;->q:J

    .line 55
    invoke-direct/range {v4 .. v9}, Landroidx/media3/extractor/k;-><init>(Landroidx/media3/common/b0;JJ)V

    .line 58
    :goto_1
    const/4 v0, -0x1

    .line 59
    const/4 v1, 0x1

    .line 60
    if-eq v2, v0, :cond_1

    .line 62
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/chunk/s;->q:J

    .line 64
    int-to-long v7, v2

    .line 65
    add-long/2addr v5, v7

    .line 66
    iput-wide v5, p0, Landroidx/media3/exoplayer/source/chunk/s;->q:J

    .line 68
    const v0, 0x7fffffff

    .line 71
    invoke-interface {v3, v4, v0, v1}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 74
    move-result v2

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/chunk/s;->q:J

    .line 78
    long-to-int v7, v4

    .line 79
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 81
    const/4 v9, 0x0

    .line 82
    const/4 v6, 0x1

    .line 83
    const/4 v8, 0x0

    .line 84
    invoke-interface/range {v3 .. v9}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 89
    invoke-static {v0}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 92
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/chunk/s;->r:Z

    .line 94
    return-void

    .line 95
    :goto_2
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 97
    invoke-static {v1}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 100
    throw v0
.end method

.method public c()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/s;->r:Z

    .line 3
    return v0
.end method
