.class public final Landroidx/media3/datasource/cache/CacheDataSink;
.super Ljava/lang/Object;
.source "CacheDataSink.java"

# interfaces
.implements Landroidx/media3/datasource/n;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/datasource/cache/CacheDataSink$CacheDataSinkException;,
        Landroidx/media3/datasource/cache/CacheDataSink$a;
    }
.end annotation


# static fields
.field public static final k:J = 0x500000L

.field public static final l:I = 0x5000

.field private static final m:J = 0x200000L

.field private static final n:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/media3/datasource/cache/Cache;

.field private final b:J

.field private final c:I

.field private d:Landroidx/media3/datasource/v;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:J

.field private f:Ljava/io/File;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Ljava/io/OutputStream;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:J

.field private i:J

.field private j:Landroidx/media3/datasource/cache/r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "CacheDataSink"

    sput-object v0, Landroidx/media3/datasource/cache/CacheDataSink;->n:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/cache/Cache;J)V
    .locals 1

    .prologue
    const/16 v0, 0x5000

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/media3/datasource/cache/CacheDataSink;-><init>(Landroidx/media3/datasource/cache/Cache;JI)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/cache/Cache;JI)V
    .locals 4

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    const-wide/16 v1, -0x1

    if-gtz v0, :cond_1

    cmp-long v0, p2, v1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 3
    :goto_1
    const-string v3, "fragmentSize must be positive or C.LENGTH_UNSET."

    invoke-static {v0, v3}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    cmp-long v0, p2, v1

    if-eqz v0, :cond_2

    const-wide/32 v1, 0x200000

    cmp-long v1, p2, v1

    if-gez v1, :cond_2

    .line 4
    const-string v1, "CacheDataSink"

    const-string v2, "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance."

    invoke-static {v1, v2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-object p1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->a:Landroidx/media3/datasource/cache/Cache;

    if-nez v0, :cond_3

    const-wide p2, 0x7fffffffffffffffL

    .line 7
    :cond_3
    iput-wide p2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->b:J

    .line 8
    iput p4, p0, Landroidx/media3/datasource/cache/CacheDataSink;->c:I

    return-void
.end method

.method private b()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :try_start_0
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 12
    invoke-static {v0}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V

    .line 15
    iput-object v1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 17
    iget-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->f:Ljava/io/File;

    .line 19
    iput-object v1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->f:Ljava/io/File;

    .line 21
    iget-object v1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->a:Landroidx/media3/datasource/cache/Cache;

    .line 23
    iget-wide v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->h:J

    .line 25
    invoke-interface {v1, v0, v2, v3}, Landroidx/media3/datasource/cache/Cache;->p(Ljava/io/File;J)V

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    iget-object v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 32
    invoke-static {v2}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V

    .line 35
    iput-object v1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 37
    iget-object v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->f:Ljava/io/File;

    .line 39
    iput-object v1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->f:Ljava/io/File;

    .line 41
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 44
    throw v0
.end method

.method private c(Landroidx/media3/datasource/v;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v4, v0, v2

    .line 7
    if-nez v4, :cond_0

    .line 9
    :goto_0
    move-wide v8, v2

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-wide v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->i:J

    .line 13
    sub-long/2addr v0, v2

    .line 14
    iget-wide v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->e:J

    .line 16
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 19
    move-result-wide v2

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    iget-object v4, p0, Landroidx/media3/datasource/cache/CacheDataSink;->a:Landroidx/media3/datasource/cache/Cache;

    .line 23
    iget-object v5, p1, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 25
    invoke-static {v5}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    iget-wide v0, p1, Landroidx/media3/datasource/v;->g:J

    .line 30
    iget-wide v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->i:J

    .line 32
    add-long v6, v0, v2

    .line 34
    invoke-interface/range {v4 .. v9}, Landroidx/media3/datasource/cache/Cache;->i(Ljava/lang/String;JJ)Ljava/io/File;

    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->f:Ljava/io/File;

    .line 40
    new-instance p1, Ljava/io/FileOutputStream;

    .line 42
    iget-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->f:Ljava/io/File;

    .line 44
    invoke-direct {p1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 47
    iget v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->c:I

    .line 49
    if-lez v0, :cond_2

    .line 51
    iget-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->j:Landroidx/media3/datasource/cache/r;

    .line 53
    if-nez v0, :cond_1

    .line 55
    new-instance v0, Landroidx/media3/datasource/cache/r;

    .line 57
    iget v1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->c:I

    .line 59
    invoke-direct {v0, p1, v1}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;I)V

    .line 62
    iput-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->j:Landroidx/media3/datasource/cache/r;

    .line 64
    goto :goto_2

    .line 65
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/media3/datasource/cache/r;->a(Ljava/io/OutputStream;)V

    .line 68
    :goto_2
    iget-object p1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->j:Landroidx/media3/datasource/cache/r;

    .line 70
    iput-object p1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 72
    goto :goto_3

    .line 73
    :cond_2
    iput-object p1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 75
    :goto_3
    const-wide/16 v0, 0x0

    .line 77
    iput-wide v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->h:J

    .line 79
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/cache/CacheDataSink$CacheDataSinkException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 8
    const-wide/16 v2, -0x1

    .line 10
    cmp-long v0, v0, v2

    .line 12
    if-nez v0, :cond_0

    .line 14
    const/4 v0, 0x2

    .line 15
    invoke-virtual {p1, v0}, Landroidx/media3/datasource/v;->d(I)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->d:Landroidx/media3/datasource/v;

    .line 24
    return-void

    .line 25
    :cond_0
    iput-object p1, p0, Landroidx/media3/datasource/cache/CacheDataSink;->d:Landroidx/media3/datasource/v;

    .line 27
    const/4 v0, 0x4

    .line 28
    invoke-virtual {p1, v0}, Landroidx/media3/datasource/v;->d(I)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 34
    iget-wide v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->b:J

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-wide v0, 0x7fffffffffffffffL

    .line 42
    :goto_0
    iput-wide v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->e:J

    .line 44
    const-wide/16 v0, 0x0

    .line 46
    iput-wide v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->i:J

    .line 48
    :try_start_0
    invoke-direct {p0, p1}, Landroidx/media3/datasource/cache/CacheDataSink;->c(Landroidx/media3/datasource/v;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    return-void

    .line 52
    :catch_0
    move-exception p1

    .line 53
    new-instance v0, Landroidx/media3/datasource/cache/CacheDataSink$CacheDataSinkException;

    .line 55
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 58
    throw v0
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/cache/CacheDataSink$CacheDataSinkException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->d:Landroidx/media3/datasource/v;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/datasource/cache/CacheDataSink;->b()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    new-instance v1, Landroidx/media3/datasource/cache/CacheDataSink$CacheDataSinkException;

    .line 13
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 16
    throw v1
.end method

.method public write([BII)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/cache/CacheDataSink$CacheDataSinkException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/CacheDataSink;->d:Landroidx/media3/datasource/v;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_3

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-ge v1, p3, :cond_2

    .line 9
    :try_start_0
    iget-wide v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->h:J

    .line 11
    iget-wide v4, p0, Landroidx/media3/datasource/cache/CacheDataSink;->e:J

    .line 13
    cmp-long v2, v2, v4

    .line 15
    if-nez v2, :cond_1

    .line 17
    invoke-direct {p0}, Landroidx/media3/datasource/cache/CacheDataSink;->b()V

    .line 20
    invoke-direct {p0, v0}, Landroidx/media3/datasource/cache/CacheDataSink;->c(Landroidx/media3/datasource/v;)V

    .line 23
    goto :goto_1

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_1
    sub-int v2, p3, v1

    .line 28
    int-to-long v2, v2

    .line 29
    iget-wide v4, p0, Landroidx/media3/datasource/cache/CacheDataSink;->e:J

    .line 31
    iget-wide v6, p0, Landroidx/media3/datasource/cache/CacheDataSink;->h:J

    .line 33
    sub-long/2addr v4, v6

    .line 34
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 37
    move-result-wide v2

    .line 38
    long-to-int v2, v2

    .line 39
    iget-object v3, p0, Landroidx/media3/datasource/cache/CacheDataSink;->g:Ljava/io/OutputStream;

    .line 41
    invoke-static {v3}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    add-int v4, p2, v1

    .line 46
    invoke-virtual {v3, p1, v4, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 49
    add-int/2addr v1, v2

    .line 50
    iget-wide v3, p0, Landroidx/media3/datasource/cache/CacheDataSink;->h:J

    .line 52
    int-to-long v5, v2

    .line 53
    add-long/2addr v3, v5

    .line 54
    iput-wide v3, p0, Landroidx/media3/datasource/cache/CacheDataSink;->h:J

    .line 56
    iget-wide v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->i:J

    .line 58
    add-long/2addr v2, v5

    .line 59
    iput-wide v2, p0, Landroidx/media3/datasource/cache/CacheDataSink;->i:J
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    goto :goto_0

    .line 62
    :goto_2
    new-instance p2, Landroidx/media3/datasource/cache/CacheDataSink$CacheDataSinkException;

    .line 64
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 67
    throw p2

    .line 68
    :cond_2
    :goto_3
    return-void
.end method
