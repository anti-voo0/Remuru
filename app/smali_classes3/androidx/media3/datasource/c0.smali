.class public Landroidx/media3/datasource/c0;
.super Landroidx/media3/datasource/d;
.source "FileDescriptorDataSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final m:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/io/FileDescriptor;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final f:Ljava/io/FileDescriptor;

.field private final g:J

.field private final h:J

.field private i:Landroid/net/Uri;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Ljava/io/FileInputStream;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:J

.field private l:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/y9;->p()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Landroidx/media3/datasource/c0;->m:Ljava/util/Set;

    .line 7
    return-void
.end method

.method public constructor <init>(Ljava/io/FileDescriptor;JJ)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/datasource/d;-><init>(Z)V

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    iput-object p1, p0, Landroidx/media3/datasource/c0;->f:Ljava/io/FileDescriptor;

    .line 10
    iput-wide p2, p0, Landroidx/media3/datasource/c0;->g:J

    .line 12
    iput-wide p4, p0, Landroidx/media3/datasource/c0;->h:J

    .line 14
    return-void
.end method

.method private static y(Ljava/io/FileDescriptor;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/DataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    sget v0, Landroid/system/OsConstants;->SEEK_SET:I

    .line 3
    invoke-static {p0, p1, p2, v0}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J
    :try_end_0
    .catch Landroid/system/ErrnoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 10
    const/16 p2, 0x7d0

    .line 12
    invoke-direct {p1, p0, p2}, Landroidx/media3/datasource/DataSourceException;-><init>(Ljava/lang/Throwable;I)V

    .line 15
    throw p1
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)J
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/DataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p1, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 3
    iput-object v0, p0, Landroidx/media3/datasource/c0;->i:Landroid/net/Uri;

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->w(Landroidx/media3/datasource/v;)V

    .line 8
    sget-object v0, Landroidx/media3/datasource/c0;->m:Ljava/util/Set;

    .line 10
    iget-object v1, p0, Landroidx/media3/datasource/c0;->f:Ljava/io/FileDescriptor;

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_9

    .line 18
    iget-wide v0, p0, Landroidx/media3/datasource/c0;->h:J

    .line 20
    const-wide/16 v2, -0x1

    .line 22
    cmp-long v4, v0, v2

    .line 24
    const/16 v5, 0x7d8

    .line 26
    if-eqz v4, :cond_1

    .line 28
    iget-wide v6, p1, Landroidx/media3/datasource/v;->g:J

    .line 30
    cmp-long v0, v6, v0

    .line 32
    if-gtz v0, :cond_0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 37
    invoke-direct {p1, v5}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    .line 40
    throw p1

    .line 41
    :catch_0
    move-exception p1

    .line 42
    goto/16 :goto_3

    .line 44
    :catch_1
    move-exception p1

    .line 45
    goto/16 :goto_5

    .line 47
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/datasource/c0;->f:Ljava/io/FileDescriptor;

    .line 49
    iget-wide v6, p0, Landroidx/media3/datasource/c0;->g:J

    .line 51
    iget-wide v8, p1, Landroidx/media3/datasource/v;->g:J

    .line 53
    add-long/2addr v6, v8

    .line 54
    invoke-static {v0, v6, v7}, Landroidx/media3/datasource/c0;->y(Ljava/io/FileDescriptor;J)V

    .line 57
    new-instance v0, Ljava/io/FileInputStream;

    .line 59
    iget-object v1, p0, Landroidx/media3/datasource/c0;->f:Ljava/io/FileDescriptor;

    .line 61
    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 64
    iput-object v0, p0, Landroidx/media3/datasource/c0;->j:Ljava/io/FileInputStream;

    .line 66
    iget-wide v6, p0, Landroidx/media3/datasource/c0;->h:J

    .line 68
    cmp-long v1, v6, v2

    .line 70
    const-wide/16 v8, 0x0

    .line 72
    if-nez v1, :cond_4

    .line 74
    invoke-virtual {v0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Ljava/nio/channels/FileChannel;->size()J

    .line 81
    move-result-wide v6

    .line 82
    cmp-long v1, v6, v8

    .line 84
    if-nez v1, :cond_2

    .line 86
    iput-wide v2, p0, Landroidx/media3/datasource/c0;->k:J

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    invoke-virtual {v0}, Ljava/nio/channels/FileChannel;->position()J

    .line 92
    move-result-wide v0

    .line 93
    sub-long/2addr v6, v0

    .line 94
    iput-wide v6, p0, Landroidx/media3/datasource/c0;->k:J

    .line 96
    cmp-long v0, v6, v8

    .line 98
    if-ltz v0, :cond_3

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 103
    invoke-direct {p1, v5}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    .line 106
    throw p1

    .line 107
    :cond_4
    iget-wide v0, p1, Landroidx/media3/datasource/v;->g:J

    .line 109
    sub-long/2addr v6, v0

    .line 110
    iput-wide v6, p0, Landroidx/media3/datasource/c0;->k:J
    :try_end_0
    .catch Landroidx/media3/datasource/DataSourceException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    cmp-long v0, v6, v8

    .line 114
    if-ltz v0, :cond_8

    .line 116
    :goto_1
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 118
    cmp-long v4, v0, v2

    .line 120
    if-eqz v4, :cond_6

    .line 122
    iget-wide v4, p0, Landroidx/media3/datasource/c0;->k:J

    .line 124
    cmp-long v6, v4, v2

    .line 126
    if-nez v6, :cond_5

    .line 128
    goto :goto_2

    .line 129
    :cond_5
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 132
    move-result-wide v0

    .line 133
    :goto_2
    iput-wide v0, p0, Landroidx/media3/datasource/c0;->k:J

    .line 135
    :cond_6
    const/4 v0, 0x1

    .line 136
    iput-boolean v0, p0, Landroidx/media3/datasource/c0;->l:Z

    .line 138
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->x(Landroidx/media3/datasource/v;)V

    .line 141
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 143
    cmp-long p1, v0, v2

    .line 145
    if-eqz p1, :cond_7

    .line 147
    return-wide v0

    .line 148
    :cond_7
    iget-wide v0, p0, Landroidx/media3/datasource/c0;->k:J

    .line 150
    return-wide v0

    .line 151
    :cond_8
    :try_start_1
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 153
    invoke-direct {p1, v5}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    .line 156
    throw p1

    .line 157
    :cond_9
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 159
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 161
    const-string v1, "Attempted to re-use an already in-use file descriptor"

    .line 163
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 166
    const/4 v1, -0x2

    .line 167
    invoke-direct {p1, v0, v1}, Landroidx/media3/datasource/DataSourceException;-><init>(Ljava/lang/Throwable;I)V

    .line 170
    throw p1
    :try_end_1
    .catch Landroidx/media3/datasource/DataSourceException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 171
    :goto_3
    new-instance v0, Landroidx/media3/datasource/DataSourceException;

    .line 173
    instance-of v1, p1, Ljava/io/FileNotFoundException;

    .line 175
    if-eqz v1, :cond_a

    .line 177
    const/16 v1, 0x7d5

    .line 179
    goto :goto_4

    .line 180
    :cond_a
    const/16 v1, 0x7d0

    .line 182
    :goto_4
    invoke-direct {v0, p1, v1}, Landroidx/media3/datasource/DataSourceException;-><init>(Ljava/lang/Throwable;I)V

    .line 185
    throw v0

    .line 186
    :goto_5
    throw p1
.end method

.method public close()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/DataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/datasource/c0;->i:Landroid/net/Uri;

    .line 4
    sget-object v1, Landroidx/media3/datasource/c0;->m:Ljava/util/Set;

    .line 6
    iget-object v2, p0, Landroidx/media3/datasource/c0;->f:Ljava/io/FileDescriptor;

    .line 8
    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 11
    const/4 v1, 0x0

    .line 12
    :try_start_0
    iget-object v2, p0, Landroidx/media3/datasource/c0;->j:Ljava/io/FileInputStream;

    .line 14
    if-eqz v2, :cond_0

    .line 16
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v2

    .line 21
    goto :goto_2

    .line 22
    :catch_0
    move-exception v2

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    iput-object v0, p0, Landroidx/media3/datasource/c0;->j:Ljava/io/FileInputStream;

    .line 26
    iget-boolean v0, p0, Landroidx/media3/datasource/c0;->l:Z

    .line 28
    if-eqz v0, :cond_1

    .line 30
    iput-boolean v1, p0, Landroidx/media3/datasource/c0;->l:Z

    .line 32
    invoke-virtual {p0}, Landroidx/media3/datasource/d;->v()V

    .line 35
    :cond_1
    return-void

    .line 36
    :goto_1
    :try_start_1
    new-instance v3, Landroidx/media3/datasource/DataSourceException;

    .line 38
    const/16 v4, 0x7d0

    .line 40
    invoke-direct {v3, v2, v4}, Landroidx/media3/datasource/DataSourceException;-><init>(Ljava/lang/Throwable;I)V

    .line 43
    throw v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    :goto_2
    iput-object v0, p0, Landroidx/media3/datasource/c0;->j:Ljava/io/FileInputStream;

    .line 46
    iget-boolean v0, p0, Landroidx/media3/datasource/c0;->l:Z

    .line 48
    if-eqz v0, :cond_2

    .line 50
    iput-boolean v1, p0, Landroidx/media3/datasource/c0;->l:Z

    .line 52
    invoke-virtual {p0}, Landroidx/media3/datasource/d;->v()V

    .line 55
    :cond_2
    throw v2
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/c0;->i:Landroid/net/Uri;

    .line 3
    return-object v0
.end method

.method public read([BII)I
    .locals 8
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
    iget-wide v0, p0, Landroidx/media3/datasource/c0;->k:J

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
    goto :goto_0

    .line 22
    :cond_2
    int-to-long v6, p3

    .line 23
    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 26
    move-result-wide v0

    .line 27
    long-to-int p3, v0

    .line 28
    :goto_0
    :try_start_0
    iget-object v0, p0, Landroidx/media3/datasource/c0;->j:Ljava/io/FileInputStream;

    .line 30
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/FileInputStream;->read([BII)I

    .line 36
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    if-ne p1, v3, :cond_3

    .line 39
    return v3

    .line 40
    :cond_3
    iget-wide p2, p0, Landroidx/media3/datasource/c0;->k:J

    .line 42
    cmp-long v0, p2, v4

    .line 44
    if-eqz v0, :cond_4

    .line 46
    int-to-long v0, p1

    .line 47
    sub-long/2addr p2, v0

    .line 48
    iput-wide p2, p0, Landroidx/media3/datasource/c0;->k:J

    .line 50
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->u(I)V

    .line 53
    return p1

    .line 54
    :catch_0
    move-exception p1

    .line 55
    new-instance p2, Landroidx/media3/datasource/DataSourceException;

    .line 57
    const/16 p3, 0x7d0

    .line 59
    invoke-direct {p2, p1, p3}, Landroidx/media3/datasource/DataSourceException;-><init>(Ljava/lang/Throwable;I)V

    .line 62
    throw p2
.end method
