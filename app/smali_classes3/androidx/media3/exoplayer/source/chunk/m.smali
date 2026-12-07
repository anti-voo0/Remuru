.class public final Landroidx/media3/exoplayer/source/chunk/m;
.super Landroidx/media3/exoplayer/source/chunk/f;
.source "InitializationChunk.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final j:Landroidx/media3/exoplayer/source/chunk/g;

.field private k:Landroidx/media3/exoplayer/source/chunk/g$b;

.field private l:Landroidx/media3/extractor/g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:J

.field private volatile n:Z


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;Landroidx/media3/exoplayer/source/chunk/g;)V
    .locals 11
    .param p5    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    const/4 v3, 0x2

    .line 12
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v4, p3

    .line 16
    move v5, p4

    .line 17
    move-object/from16 v6, p5

    .line 19
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/source/chunk/f;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;ILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 22
    move-object/from16 p1, p6

    .line 24
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/m;->j:Landroidx/media3/exoplayer/source/chunk/g;

    .line 26
    return-void
.end method


# virtual methods
.method public a()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->m:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/m;->j:Landroidx/media3/exoplayer/source/chunk/g;

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/m;->k:Landroidx/media3/exoplayer/source/chunk/g$b;

    .line 13
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    invoke-interface/range {v1 .. v6}, Landroidx/media3/exoplayer/source/chunk/g;->d(Landroidx/media3/exoplayer/source/chunk/g$b;JJ)V

    .line 26
    :cond_0
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 28
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/chunk/m;->m:J

    .line 30
    invoke-virtual {v0, v1, v2}, Landroidx/media3/datasource/v;->e(J)Landroidx/media3/datasource/v;

    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Landroidx/media3/extractor/k;

    .line 36
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 38
    iget-wide v3, v0, Landroidx/media3/datasource/v;->g:J

    .line 40
    invoke-virtual {v2, v0}, Landroidx/media3/datasource/k1;->a(Landroidx/media3/datasource/v;)J

    .line 43
    move-result-wide v5

    .line 44
    invoke-direct/range {v1 .. v6}, Landroidx/media3/extractor/k;-><init>(Landroidx/media3/common/b0;JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 47
    :goto_0
    :try_start_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->n:Z

    .line 49
    if-nez v0, :cond_1

    .line 51
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->j:Landroidx/media3/exoplayer/source/chunk/g;

    .line 53
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/source/chunk/g;->a(Landroidx/media3/extractor/t;)Z

    .line 56
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    if-eqz v0, :cond_1

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    :try_start_2
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->getPosition()J

    .line 65
    move-result-wide v0

    .line 66
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 68
    iget-wide v2, v2, Landroidx/media3/datasource/v;->g:J

    .line 70
    sub-long/2addr v0, v2

    .line 71
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->m:J

    .line 73
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->j:Landroidx/media3/exoplayer/source/chunk/g;

    .line 75
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/chunk/g;->c()Landroidx/media3/extractor/g;

    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->l:Landroidx/media3/extractor/g;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 81
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 83
    invoke-static {v0}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 86
    return-void

    .line 87
    :catchall_1
    move-exception v0

    .line 88
    goto :goto_2

    .line 89
    :goto_1
    :try_start_3
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->getPosition()J

    .line 92
    move-result-wide v1

    .line 93
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 95
    iget-wide v3, v3, Landroidx/media3/datasource/v;->g:J

    .line 97
    sub-long/2addr v1, v3

    .line 98
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/chunk/m;->m:J

    .line 100
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/m;->j:Landroidx/media3/exoplayer/source/chunk/g;

    .line 102
    invoke-interface {v1}, Landroidx/media3/exoplayer/source/chunk/g;->c()Landroidx/media3/extractor/g;

    .line 105
    move-result-object v1

    .line 106
    iput-object v1, p0, Landroidx/media3/exoplayer/source/chunk/m;->l:Landroidx/media3/extractor/g;

    .line 108
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 109
    :goto_2
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 111
    invoke-static {v1}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 114
    throw v0
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->n:Z

    .line 4
    return-void
.end method

.method public g()Landroidx/media3/extractor/g;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/m;->l:Landroidx/media3/extractor/g;

    .line 3
    return-object v0
.end method

.method public h(Landroidx/media3/exoplayer/source/chunk/g$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/m;->k:Landroidx/media3/exoplayer/source/chunk/g$b;

    .line 3
    return-void
.end method
