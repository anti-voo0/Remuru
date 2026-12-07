.class public final Landroidx/media3/exoplayer/offline/z;
.super Ljava/lang/Object;
.source "ProgressiveDownloader.java"

# interfaces
.implements Landroidx/media3/exoplayer/offline/u;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field final b:Landroidx/media3/datasource/v;
    .annotation build Landroidx/annotation/m1;
        otherwise = 0x2
    .end annotation
.end field

.field private final c:Landroidx/media3/datasource/cache/a;

.field private final d:Landroidx/media3/datasource/cache/h;

.field private final e:Landroidx/media3/common/PriorityTaskManager;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Landroidx/media3/exoplayer/offline/u$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private volatile g:Landroidx/media3/common/util/u0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/u0<",
            "Ljava/lang/Void;",
            "Ljava/io/IOException;",
            ">;"
        }
    .end annotation
.end field

.field private volatile h:Z


# direct methods
.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;)V
    .locals 8

    .prologue
    .line 1
    new-instance v3, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const-wide/16 v4, 0x0

    const-wide/16 v6, -0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 2
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/offline/z;-><init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJ)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;JJ)V
    .locals 8

    .prologue
    .line 3
    new-instance v3, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-wide v4, p3

    move-wide v6, p5

    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/offline/z;-><init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJ)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;)V
    .locals 8

    .prologue
    const-wide/16 v4, 0x0

    const-wide/16 v6, -0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 4
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/offline/z;-><init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJ)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJ)V
    .locals 1

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p3, p0, Landroidx/media3/exoplayer/offline/z;->a:Ljava/util/concurrent/Executor;

    .line 8
    iget-object p3, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 9
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    new-instance p3, Landroidx/media3/datasource/v$b;

    invoke-direct {p3}, Landroidx/media3/datasource/v$b;-><init>()V

    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    iget-object v0, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 11
    invoke-virtual {p3, v0}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    iget-object p1, p1, Landroidx/media3/common/z0$h;->f:Ljava/lang/String;

    .line 12
    invoke-virtual {p3, p1}, Landroidx/media3/datasource/v$b;->g(Ljava/lang/String;)Landroidx/media3/datasource/v$b;

    const/4 p1, 0x4

    .line 13
    invoke-virtual {p3, p1}, Landroidx/media3/datasource/v$b;->c(I)Landroidx/media3/datasource/v$b;

    .line 14
    invoke-virtual {p3, p4, p5}, Landroidx/media3/datasource/v$b;->i(J)Landroidx/media3/datasource/v$b;

    .line 15
    invoke-virtual {p3, p6, p7}, Landroidx/media3/datasource/v$b;->h(J)Landroidx/media3/datasource/v$b;

    .line 16
    invoke-virtual {p3}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/z;->b:Landroidx/media3/datasource/v;

    .line 17
    invoke-virtual {p2}, Landroidx/media3/datasource/cache/a$d;->d()Landroidx/media3/datasource/cache/a;

    move-result-object p3

    iput-object p3, p0, Landroidx/media3/exoplayer/offline/z;->c:Landroidx/media3/datasource/cache/a;

    .line 18
    new-instance p4, Landroidx/media3/exoplayer/offline/y;

    invoke-direct {p4, p0}, Landroidx/media3/exoplayer/offline/y;-><init>(Landroidx/media3/exoplayer/offline/z;)V

    .line 19
    new-instance p5, Landroidx/media3/datasource/cache/h;

    const/4 p6, 0x0

    invoke-direct {p5, p3, p1, p6, p4}, Landroidx/media3/datasource/cache/h;-><init>(Landroidx/media3/datasource/cache/a;Landroidx/media3/datasource/v;[BLandroidx/media3/datasource/cache/h$a;)V

    iput-object p5, p0, Landroidx/media3/exoplayer/offline/z;->d:Landroidx/media3/datasource/cache/h;

    .line 20
    invoke-virtual {p2}, Landroidx/media3/datasource/cache/a$d;->i()Landroidx/media3/common/PriorityTaskManager;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/offline/z;->e:Landroidx/media3/common/PriorityTaskManager;

    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/offline/z;JJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/media3/exoplayer/offline/z;->d(JJJ)V

    .line 4
    return-void
.end method

.method static synthetic c(Landroidx/media3/exoplayer/offline/z;)Landroidx/media3/datasource/cache/h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/offline/z;->d:Landroidx/media3/datasource/cache/h;

    .line 3
    return-object p0
.end method

.method private d(JJJ)V
    .locals 6

    .prologue
    .line 1
    iget-object p5, p0, Landroidx/media3/exoplayer/offline/z;->f:Landroidx/media3/exoplayer/offline/u$a;

    .line 3
    if-nez p5, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const-wide/16 p5, -0x1

    .line 8
    cmp-long p5, p1, p5

    .line 10
    if-eqz p5, :cond_2

    .line 12
    const-wide/16 p5, 0x0

    .line 14
    cmp-long p5, p1, p5

    .line 16
    if-nez p5, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-static {p3, p4, p1, p2}, Landroidx/media3/common/util/r1;->Y1(JJ)F

    .line 22
    move-result p5

    .line 23
    :goto_0
    move v5, p5

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    :goto_1
    const/high16 p5, -0x40800000    # -1.0f

    .line 27
    goto :goto_0

    .line 28
    :goto_2
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/z;->f:Landroidx/media3/exoplayer/offline/u$a;

    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    move-wide v1, p1

    .line 34
    move-wide v3, p3

    .line 35
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/offline/u$a;->a(JJF)V

    .line 38
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/offline/u$a;)V
    .locals 3
    .param p1    # Landroidx/media3/exoplayer/offline/u$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/z;->f:Landroidx/media3/exoplayer/offline/u$a;

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/offline/z;->e:Landroidx/media3/common/PriorityTaskManager;

    .line 5
    const/16 v0, -0xfa0

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1, v0}, Landroidx/media3/common/PriorityTaskManager;->a(I)V

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    if-nez p1, :cond_5

    .line 15
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/offline/z;->h:Z

    .line 17
    if-nez v1, :cond_5

    .line 19
    new-instance v1, Landroidx/media3/exoplayer/offline/z$a;

    .line 21
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/offline/z$a;-><init>(Landroidx/media3/exoplayer/offline/z;)V

    .line 24
    iput-object v1, p0, Landroidx/media3/exoplayer/offline/z;->g:Landroidx/media3/common/util/u0;

    .line 26
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/z;->e:Landroidx/media3/common/PriorityTaskManager;

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-virtual {v1, v0}, Landroidx/media3/common/PriorityTaskManager;->b(I)V

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/z;->a:Ljava/util/concurrent/Executor;

    .line 38
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/z;->g:Landroidx/media3/common/util/u0;

    .line 40
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    :try_start_1
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/z;->g:Landroidx/media3/common/util/u0;

    .line 45
    invoke-virtual {v1}, Landroidx/media3/common/util/u0;->get()Ljava/lang/Object;
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    const/4 p1, 0x1

    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception v1

    .line 51
    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    instance-of v2, v1, Landroidx/media3/common/PriorityTaskManager$PriorityTooLowException;

    .line 60
    if-eqz v2, :cond_2

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    instance-of p1, v1, Ljava/io/IOException;

    .line 65
    if-eqz p1, :cond_3

    .line 67
    check-cast v1, Ljava/io/IOException;

    .line 69
    throw v1

    .line 70
    :cond_3
    invoke-static {v1}, Landroidx/media3/common/util/r1;->x2(Ljava/lang/Throwable;)V

    .line 73
    const/4 p1, 0x0

    .line 74
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    :goto_2
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/z;->g:Landroidx/media3/common/util/u0;

    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    invoke-virtual {v1}, Landroidx/media3/common/util/u0;->a()V

    .line 83
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/z;->e:Landroidx/media3/common/PriorityTaskManager;

    .line 85
    if-eqz v1, :cond_4

    .line 87
    invoke-virtual {v1, v0}, Landroidx/media3/common/PriorityTaskManager;->e(I)V

    .line 90
    :cond_4
    throw p1

    .line 91
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/offline/z;->g:Landroidx/media3/common/util/u0;

    .line 93
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    invoke-virtual {p1}, Landroidx/media3/common/util/u0;->a()V

    .line 99
    iget-object p1, p0, Landroidx/media3/exoplayer/offline/z;->e:Landroidx/media3/common/PriorityTaskManager;

    .line 101
    if-eqz p1, :cond_6

    .line 103
    invoke-virtual {p1, v0}, Landroidx/media3/common/PriorityTaskManager;->e(I)V

    .line 106
    :cond_6
    return-void
.end method

.method public cancel()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/offline/z;->h:Z

    .line 4
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/z;->g:Landroidx/media3/common/util/u0;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-virtual {v1, v0}, Landroidx/media3/common/util/u0;->cancel(Z)Z

    .line 11
    :cond_0
    return-void
.end method

.method public remove()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/offline/z;->c:Landroidx/media3/datasource/cache/a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/datasource/cache/a;->v()Landroidx/media3/datasource/cache/Cache;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/offline/z;->c:Landroidx/media3/datasource/cache/a;

    .line 9
    invoke-virtual {v1}, Landroidx/media3/datasource/cache/a;->w()Landroidx/media3/datasource/cache/f;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/offline/z;->b:Landroidx/media3/datasource/v;

    .line 15
    invoke-interface {v1, v2}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v0, v1}, Landroidx/media3/datasource/cache/Cache;->g(Ljava/lang/String;)V

    .line 22
    return-void
.end method
