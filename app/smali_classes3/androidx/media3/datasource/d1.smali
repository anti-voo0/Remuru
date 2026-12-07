.class public Landroidx/media3/datasource/d1;
.super Landroidx/media3/datasource/d;
.source "MediaDataSourceAdapter.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final f:Landroid/media/MediaDataSource;

.field private g:Landroid/net/Uri;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:J

.field private i:J

.field private j:Z


# direct methods
.method public constructor <init>(Landroid/media/MediaDataSource;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/datasource/d;-><init>(Z)V

    .line 4
    iput-object p1, p0, Landroidx/media3/datasource/d1;->f:Landroid/media/MediaDataSource;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 3
    iput-object v0, p0, Landroidx/media3/datasource/d1;->g:Landroid/net/Uri;

    .line 5
    iget-wide v0, p1, Landroidx/media3/datasource/v;->g:J

    .line 7
    iput-wide v0, p0, Landroidx/media3/datasource/d1;->h:J

    .line 9
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->w(Landroidx/media3/datasource/v;)V

    .line 12
    iget-object v0, p0, Landroidx/media3/datasource/d1;->f:Landroid/media/MediaDataSource;

    .line 14
    invoke-virtual {v0}, Landroid/media/MediaDataSource;->getSize()J

    .line 17
    move-result-wide v0

    .line 18
    const-wide/16 v2, -0x1

    .line 20
    cmp-long v0, v0, v2

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget-wide v0, p0, Landroidx/media3/datasource/d1;->h:J

    .line 26
    iget-object v4, p0, Landroidx/media3/datasource/d1;->f:Landroid/media/MediaDataSource;

    .line 28
    invoke-virtual {v4}, Landroid/media/MediaDataSource;->getSize()J

    .line 31
    move-result-wide v4

    .line 32
    cmp-long v0, v0, v4

    .line 34
    if-gtz v0, :cond_0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 39
    const/16 v0, 0x7d8

    .line 41
    invoke-direct {p1, v0}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    .line 44
    throw p1

    .line 45
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/datasource/d1;->f:Landroid/media/MediaDataSource;

    .line 47
    invoke-virtual {v0}, Landroid/media/MediaDataSource;->getSize()J

    .line 50
    move-result-wide v0

    .line 51
    cmp-long v0, v0, v2

    .line 53
    if-nez v0, :cond_2

    .line 55
    iput-wide v2, p0, Landroidx/media3/datasource/d1;->i:J

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    iget-object v0, p0, Landroidx/media3/datasource/d1;->f:Landroid/media/MediaDataSource;

    .line 60
    invoke-virtual {v0}, Landroid/media/MediaDataSource;->getSize()J

    .line 63
    move-result-wide v0

    .line 64
    iget-wide v4, p0, Landroidx/media3/datasource/d1;->h:J

    .line 66
    sub-long/2addr v0, v4

    .line 67
    iput-wide v0, p0, Landroidx/media3/datasource/d1;->i:J

    .line 69
    :goto_1
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 71
    cmp-long v4, v0, v2

    .line 73
    if-eqz v4, :cond_4

    .line 75
    iget-wide v4, p0, Landroidx/media3/datasource/d1;->i:J

    .line 77
    cmp-long v6, v4, v2

    .line 79
    if-nez v6, :cond_3

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 85
    move-result-wide v0

    .line 86
    :goto_2
    iput-wide v0, p0, Landroidx/media3/datasource/d1;->i:J

    .line 88
    :cond_4
    const/4 v0, 0x1

    .line 89
    iput-boolean v0, p0, Landroidx/media3/datasource/d1;->j:Z

    .line 91
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->x(Landroidx/media3/datasource/v;)V

    .line 94
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 96
    cmp-long p1, v0, v2

    .line 98
    if-eqz p1, :cond_5

    .line 100
    return-wide v0

    .line 101
    :cond_5
    iget-wide v0, p0, Landroidx/media3/datasource/d1;->i:J

    .line 103
    return-wide v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/datasource/d1;->g:Landroid/net/Uri;

    .line 4
    iget-boolean v0, p0, Landroidx/media3/datasource/d1;->j:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Landroidx/media3/datasource/d1;->j:Z

    .line 11
    invoke-virtual {p0}, Landroidx/media3/datasource/d;->v()V

    .line 14
    :cond_0
    return-void
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/d1;->g:Landroid/net/Uri;

    .line 3
    return-object v0
.end method

.method public read([BII)I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/DataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-wide v0, p0, Landroidx/media3/datasource/d1;->i:J

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    cmp-long v2, v0, v2

    .line 11
    const/4 v3, -0x1

    .line 12
    if-nez v2, :cond_1

    .line 14
    return v3

    .line 15
    :cond_1
    const-wide/16 v4, -0x1

    .line 17
    cmp-long v2, v0, v4

    .line 19
    if-nez v2, :cond_2

    .line 21
    :goto_0
    move v11, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    int-to-long v6, p3

    .line 24
    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 27
    move-result-wide v0

    .line 28
    long-to-int p3, v0

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    :try_start_0
    iget-object v6, p0, Landroidx/media3/datasource/d1;->f:Landroid/media/MediaDataSource;

    .line 32
    iget-wide v7, p0, Landroidx/media3/datasource/d1;->h:J

    .line 34
    move-object v9, p1

    .line 35
    move v10, p2

    .line 36
    invoke-virtual/range {v6 .. v11}, Landroid/media/MediaDataSource;->readAt(J[BII)I

    .line 39
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    if-ne p1, v3, :cond_3

    .line 42
    return v3

    .line 43
    :cond_3
    iget-wide p2, p0, Landroidx/media3/datasource/d1;->h:J

    .line 45
    int-to-long v0, p1

    .line 46
    add-long/2addr p2, v0

    .line 47
    iput-wide p2, p0, Landroidx/media3/datasource/d1;->h:J

    .line 49
    iget-wide p2, p0, Landroidx/media3/datasource/d1;->i:J

    .line 51
    cmp-long v2, p2, v4

    .line 53
    if-eqz v2, :cond_4

    .line 55
    sub-long/2addr p2, v0

    .line 56
    iput-wide p2, p0, Landroidx/media3/datasource/d1;->i:J

    .line 58
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->u(I)V

    .line 61
    return p1

    .line 62
    :catch_0
    move-exception v0

    .line 63
    move-object p1, v0

    .line 64
    new-instance p2, Landroidx/media3/datasource/DataSourceException;

    .line 66
    const/16 p3, 0x7d0

    .line 68
    invoke-direct {p2, p1, p3}, Landroidx/media3/datasource/DataSourceException;-><init>(Ljava/lang/Throwable;I)V

    .line 71
    throw p2
.end method
