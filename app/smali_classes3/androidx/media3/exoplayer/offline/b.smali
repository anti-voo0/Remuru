.class public Landroidx/media3/exoplayer/offline/b;
.super Ljava/lang/Object;
.source "DefaultDownloaderFactory.java"

# interfaces
.implements Landroidx/media3/exoplayer/offline/v;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/datasource/cache/a$d;

.field private final b:Ljava/util/concurrent/Executor;

.field private final c:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/exoplayer/offline/c0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/cache/a$d;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/offline/b;-><init>(Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b;->a:Landroidx/media3/datasource/cache/a$d;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/offline/b;->b:Ljava/util/concurrent/Executor;

    .line 7
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b;->c:Landroid/util/SparseArray;

    return-void
.end method

.method private b(Landroidx/media3/exoplayer/offline/DownloadRequest;I)Landroidx/media3/exoplayer/offline/u;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b;->a:Landroidx/media3/datasource/cache/a$d;

    .line 3
    invoke-direct {p0, p2, v0}, Landroidx/media3/exoplayer/offline/b;->d(ILandroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;

    .line 6
    move-result-object p2

    .line 7
    new-instance v0, Landroidx/media3/common/z0$c;

    .line 9
    invoke-direct {v0}, Landroidx/media3/common/z0$c;-><init>()V

    .line 12
    iget-object v1, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->b:Landroid/net/Uri;

    .line 14
    invoke-virtual {v0, v1}, Landroidx/media3/common/z0$c;->M(Landroid/net/Uri;)Landroidx/media3/common/z0$c;

    .line 17
    iget-object v1, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->d:Ljava/util/List;

    .line 19
    invoke-virtual {v0, v1}, Landroidx/media3/common/z0$c;->I(Ljava/util/List;)Landroidx/media3/common/z0$c;

    .line 22
    iget-object v1, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->f:Ljava/lang/String;

    .line 24
    invoke-virtual {v0, v1}, Landroidx/media3/common/z0$c;->l(Ljava/lang/String;)Landroidx/media3/common/z0$c;

    .line 27
    invoke-virtual {v0}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->i:Landroidx/media3/exoplayer/offline/DownloadRequest$TimeRange;

    .line 33
    if-eqz v1, :cond_0

    .line 35
    iget-wide v1, v1, Landroidx/media3/exoplayer/offline/DownloadRequest$TimeRange;->a:J

    .line 37
    invoke-interface {p2, v1, v2}, Landroidx/media3/exoplayer/offline/c0;->a(J)Landroidx/media3/exoplayer/offline/c0;

    .line 40
    move-result-object v1

    .line 41
    iget-object p1, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->i:Landroidx/media3/exoplayer/offline/DownloadRequest$TimeRange;

    .line 43
    iget-wide v2, p1, Landroidx/media3/exoplayer/offline/DownloadRequest$TimeRange;->b:J

    .line 45
    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/offline/c0;->c(J)Landroidx/media3/exoplayer/offline/c0;

    .line 48
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/offline/b;->b:Ljava/util/concurrent/Executor;

    .line 50
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/offline/c0;->e(Ljava/util/concurrent/Executor;)Landroidx/media3/exoplayer/offline/c0;

    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/offline/c0;->b(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/offline/b0;

    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method private static c(Ljava/lang/Class;Landroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/media3/exoplayer/offline/c0;",
            ">;",
            "Landroidx/media3/datasource/cache/a$d;",
            ")",
            "Landroidx/media3/exoplayer/offline/c0;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    const-class v0, Landroidx/media3/datasource/cache/a$d;

    .line 3
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 10
    move-result-object p0

    .line 11
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroidx/media3/exoplayer/offline/c0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    const-string v0, "Downloader factory missing"

    .line 27
    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    throw p1
.end method

.method private d(ILandroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b;->c:Landroid/util/SparseArray;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/common/util/r1;->z(Landroid/util/SparseArray;I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p2, p0, Landroidx/media3/exoplayer/offline/b;->c:Landroid/util/SparseArray;

    .line 11
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/media3/exoplayer/offline/c0;

    .line 17
    return-object p1

    .line 18
    :cond_0
    :try_start_0
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/offline/b;->e(ILandroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;

    .line 21
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    return-object p1

    .line 23
    :catch_0
    move-exception p2

    .line 24
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    const-string v1, "Module missing for content type "

    .line 28
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v0, p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    throw v0
.end method

.method private e(ILandroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Landroidx/media3/exoplayer/offline/c0;

    .line 3
    if-eqz p1, :cond_2

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p1, v1, :cond_1

    .line 8
    const/4 v1, 0x2

    .line 9
    if-ne p1, v1, :cond_0

    .line 11
    const-string v1, "androidx.media3.exoplayer.hls.offline.HlsDownloader$Factory"

    .line 13
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0, p2}, Landroidx/media3/exoplayer/offline/b;->c(Ljava/lang/Class;Landroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;

    .line 24
    move-result-object p2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 28
    const-string v0, "Unsupported type: "

    .line 30
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    throw p2

    .line 38
    :cond_1
    const-string v1, "androidx.media3.exoplayer.smoothstreaming.offline.SsDownloader$Factory"

    .line 40
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0, p2}, Landroidx/media3/exoplayer/offline/b;->c(Ljava/lang/Class;Landroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;

    .line 51
    move-result-object p2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const-class v1, Landroidx/media3/exoplayer/dash/offline/c$b;

    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0, p2}, Landroidx/media3/exoplayer/offline/b;->c(Ljava/lang/Class;Landroidx/media3/datasource/cache/a$d;)Landroidx/media3/exoplayer/offline/c0;

    .line 62
    move-result-object p2

    .line 63
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/b;->c:Landroid/util/SparseArray;

    .line 65
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 68
    return-object p2
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/offline/DownloadRequest;)Landroidx/media3/exoplayer/offline/u;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->b:Landroid/net/Uri;

    .line 3
    iget-object v1, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->c:Ljava/lang/String;

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->i1(Landroid/net/Uri;Ljava/lang/String;)I

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_3

    .line 17
    const/4 v1, 0x4

    .line 18
    if-ne v0, v1, :cond_2

    .line 20
    iget-object v0, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->h:Landroidx/media3/exoplayer/offline/DownloadRequest$ByteRange;

    .line 22
    new-instance v1, Landroidx/media3/exoplayer/offline/z;

    .line 24
    new-instance v2, Landroidx/media3/common/z0$c;

    .line 26
    invoke-direct {v2}, Landroidx/media3/common/z0$c;-><init>()V

    .line 29
    iget-object v3, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->b:Landroid/net/Uri;

    .line 31
    invoke-virtual {v2, v3}, Landroidx/media3/common/z0$c;->M(Landroid/net/Uri;)Landroidx/media3/common/z0$c;

    .line 34
    iget-object p1, p1, Landroidx/media3/exoplayer/offline/DownloadRequest;->f:Ljava/lang/String;

    .line 36
    invoke-virtual {v2, p1}, Landroidx/media3/common/z0$c;->l(Ljava/lang/String;)Landroidx/media3/common/z0$c;

    .line 39
    invoke-virtual {v2}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    .line 42
    move-result-object v2

    .line 43
    iget-object v3, p0, Landroidx/media3/exoplayer/offline/b;->a:Landroidx/media3/datasource/cache/a$d;

    .line 45
    iget-object v4, p0, Landroidx/media3/exoplayer/offline/b;->b:Ljava/util/concurrent/Executor;

    .line 47
    if-eqz v0, :cond_0

    .line 49
    iget-wide v5, v0, Landroidx/media3/exoplayer/offline/DownloadRequest$ByteRange;->a:J

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const-wide/16 v5, 0x0

    .line 54
    :goto_0
    if-eqz v0, :cond_1

    .line 56
    iget-wide v7, v0, Landroidx/media3/exoplayer/offline/DownloadRequest$ByteRange;->b:J

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const-wide/16 v7, -0x1

    .line 61
    :goto_1
    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/offline/z;-><init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJ)V

    .line 64
    return-object v1

    .line 65
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 67
    const-string v1, "Unsupported type: "

    .line 69
    invoke-static {v1, v0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 72
    move-result-object v0

    .line 73
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    throw p1

    .line 77
    :cond_3
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/offline/b;->b(Landroidx/media3/exoplayer/offline/DownloadRequest;I)Landroidx/media3/exoplayer/offline/u;

    .line 80
    move-result-object p1

    .line 81
    return-object p1
.end method
