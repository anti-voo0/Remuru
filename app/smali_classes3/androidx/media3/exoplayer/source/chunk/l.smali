.class public abstract Landroidx/media3/exoplayer/source/chunk/l;
.super Landroidx/media3/exoplayer/source/chunk/f;
.source "DataChunk.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final l:I = 0x4000


# instance fields
.field private j:[B

.field private volatile k:Z


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;ILandroidx/media3/common/m0;ILjava/lang/Object;[B)V
    .locals 11
    .param p6    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    move-object v0, p0

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move v3, p3

    .line 15
    move-object v4, p4

    .line 16
    move/from16 v5, p5

    .line 18
    move-object/from16 v6, p6

    .line 20
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/source/chunk/f;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;ILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 23
    if-nez p7, :cond_0

    .line 25
    sget-object p1, Landroidx/media3/common/util/r1;->f:[B

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object/from16 p1, p7

    .line 30
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/l;->j:[B

    .line 32
    return-void
.end method

.method private i(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/l;->j:[B

    .line 3
    array-length v1, v0

    .line 4
    add-int/lit16 p1, p1, 0x4000

    .line 6
    if-ge v1, p1, :cond_0

    .line 8
    array-length p1, v0

    .line 9
    add-int/lit16 p1, p1, 0x4000

    .line 11
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/l;->j:[B

    .line 17
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/datasource/k1;->a(Landroidx/media3/datasource/v;)J

    .line 8
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :cond_0
    :goto_0
    const/4 v2, -0x1

    .line 11
    if-eq v0, v2, :cond_1

    .line 13
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/l;->k:Z

    .line 15
    if-nez v0, :cond_1

    .line 17
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/source/chunk/l;->i(I)V

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 22
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/l;->j:[B

    .line 24
    const/16 v4, 0x4000

    .line 26
    invoke-virtual {v0, v3, v1, v4}, Landroidx/media3/datasource/k1;->read([BII)I

    .line 29
    move-result v0

    .line 30
    if-eq v0, v2, :cond_0

    .line 32
    add-int/2addr v1, v0

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/l;->k:Z

    .line 38
    if-nez v0, :cond_2

    .line 40
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/l;->j:[B

    .line 42
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/source/chunk/l;->g([BI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 47
    invoke-static {v0}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 50
    return-void

    .line 51
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 53
    invoke-static {v1}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 56
    throw v0
.end method

.method public final c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/l;->k:Z

    .line 4
    return-void
.end method

.method protected abstract g([BI)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public h()[B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/l;->j:[B

    .line 3
    return-object v0
.end method
