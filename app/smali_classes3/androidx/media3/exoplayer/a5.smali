.class public final Landroidx/media3/exoplayer/a5;
.super Ljava/lang/Object;
.source "MetadataRetrieverInternal.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/a5$e;,
        Landroidx/media3/exoplayer/a5$d;,
        Landroidx/media3/exoplayer/a5$f;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/z0;

.field private final b:Landroidx/media3/exoplayer/source/s0$a;

.field private final c:Landroidx/media3/common/util/k;

.field private final d:Ljava/lang/Object;

.field private final e:Ljava/util/List;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;>;"
        }
    .end annotation
.end field

.field private f:Lcom/google/common/util/concurrent/m2;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/util/concurrent/m2<",
            "Landroidx/media3/exoplayer/a5$d;",
            ">;"
        }
    .end annotation
.end field

.field private g:Landroidx/media3/exoplayer/a5$e;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private h:Z
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/a5;->a:Landroidx/media3/common/z0;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/a5;->b:Landroidx/media3/exoplayer/source/s0$a;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/a5;->c:Landroidx/media3/common/util/k;

    .line 10
    new-instance p1, Ljava/lang/Object;

    .line 12
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 17
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/a5;->e:Ljava/util/List;

    .line 24
    return-void
.end method

.method public static a(Landroidx/media3/exoplayer/a5;Landroidx/media3/exoplayer/source/f2;Landroidx/media3/common/o4;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Landroidx/media3/exoplayer/a5;->f:Lcom/google/common/util/concurrent/m2;

    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    new-instance v1, Landroidx/media3/exoplayer/a5$d;

    .line 11
    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/a5$d;-><init>(Landroidx/media3/exoplayer/source/f2;Landroidx/media3/common/o4;)V

    .line 14
    invoke-virtual {p0, v1}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z

    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0
.end method

.method public static b(Landroidx/media3/exoplayer/a5;Ljava/lang/Exception;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Landroidx/media3/exoplayer/a5;->f:Lcom/google/common/util/concurrent/m2;

    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-virtual {p0, p1}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p0
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/a5;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Landroidx/media3/exoplayer/a5;->g:Landroidx/media3/exoplayer/a5$e;

    .line 6
    if-eqz p0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a5$e;->g()V

    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method private g()V
    .locals 7
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->f:Lcom/google/common/util/concurrent/m2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/a5;->f:Lcom/google/common/util/concurrent/m2;

    .line 11
    new-instance v1, Landroidx/media3/exoplayer/a5$e;

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/a5;->b:Landroidx/media3/exoplayer/source/s0$a;

    .line 15
    iget-object v3, p0, Landroidx/media3/exoplayer/a5;->a:Landroidx/media3/common/z0;

    .line 17
    iget-object v4, p0, Landroidx/media3/exoplayer/a5;->c:Landroidx/media3/common/util/k;

    .line 19
    new-instance v5, Landroidx/media3/exoplayer/y4;

    .line 21
    invoke-direct {v5, p0}, Landroidx/media3/exoplayer/y4;-><init>(Landroidx/media3/exoplayer/a5;)V

    .line 24
    new-instance v6, Landroidx/media3/exoplayer/z4;

    .line 26
    invoke-direct {v6, p0}, Landroidx/media3/exoplayer/z4;-><init>(Landroidx/media3/exoplayer/a5;)V

    .line 29
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/a5$e;-><init>(Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/common/z0;Landroidx/media3/common/util/k;Landroidx/media3/exoplayer/a5$e$c;Landroidx/media3/exoplayer/a5$e$b;)V

    .line 32
    iput-object v1, p0, Landroidx/media3/exoplayer/a5;->g:Landroidx/media3/exoplayer/a5$e;

    .line 34
    invoke-virtual {v1}, Landroidx/media3/exoplayer/a5$e;->f()V

    .line 37
    :cond_0
    return-void
.end method


# virtual methods
.method public close()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/a5;->h:Z

    .line 6
    if-eqz v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p0, Landroidx/media3/exoplayer/a5;->h:Z

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/a5;->e:Ljava/util/List;

    .line 17
    invoke-static {v1}, Lcom/google/common/util/concurrent/h1;->B(Ljava/lang/Iterable;)Lcom/google/common/util/concurrent/h1$c;

    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Landroidx/media3/exoplayer/x4;

    .line 23
    invoke-direct {v2, p0}, Landroidx/media3/exoplayer/x4;-><init>(Landroidx/media3/exoplayer/a5;)V

    .line 26
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v1, v2, v3}, Lcom/google/common/util/concurrent/h1$c;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)Lcom/google/common/util/concurrent/t1;

    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw v1
.end method

.method public d()Lcom/google/common/util/concurrent/t1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/a5;->h:Z

    .line 6
    if-eqz v1, :cond_0

    .line 8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 10
    const-string v2, "Retriever is released."

    .line 12
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-static {v1}, Lcom/google/common/util/concurrent/h1;->n(Ljava/lang/Throwable;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    monitor-exit v0

    .line 20
    return-object v1

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a5;->e()Lcom/google/common/util/concurrent/t1;

    .line 26
    move-result-object v1

    .line 27
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Landroidx/media3/exoplayer/a5;->e:Ljava/util/List;

    .line 33
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    new-instance v3, Landroidx/media3/exoplayer/a5$c;

    .line 38
    invoke-direct {v3, p0, v2}, Landroidx/media3/exoplayer/a5$c;-><init>(Landroidx/media3/exoplayer/a5;Lcom/google/common/util/concurrent/m2;)V

    .line 41
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 44
    move-result-object v4

    .line 45
    invoke-static {v1, v3, v4}, Lcom/google/common/util/concurrent/h1;->c(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/e1;Ljava/util/concurrent/Executor;)V

    .line 48
    monitor-exit v0

    .line 49
    return-object v2

    .line 50
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    throw v1
.end method

.method public e()Lcom/google/common/util/concurrent/t1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/common/o4;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/a5;->h:Z

    .line 6
    if-eqz v1, :cond_0

    .line 8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 10
    const-string v2, "Retriever is released."

    .line 12
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-static {v1}, Lcom/google/common/util/concurrent/h1;->n(Ljava/lang/Throwable;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    monitor-exit v0

    .line 20
    return-object v1

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/a5;->g()V

    .line 26
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Landroidx/media3/exoplayer/a5;->e:Ljava/util/List;

    .line 32
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    iget-object v2, p0, Landroidx/media3/exoplayer/a5;->f:Lcom/google/common/util/concurrent/m2;

    .line 37
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    new-instance v3, Landroidx/media3/exoplayer/a5$b;

    .line 42
    invoke-direct {v3, p0, v1}, Landroidx/media3/exoplayer/a5$b;-><init>(Landroidx/media3/exoplayer/a5;Lcom/google/common/util/concurrent/m2;)V

    .line 45
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 48
    move-result-object v4

    .line 49
    invoke-static {v2, v3, v4}, Lcom/google/common/util/concurrent/h1;->c(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/e1;Ljava/util/concurrent/Executor;)V

    .line 52
    monitor-exit v0

    .line 53
    return-object v1

    .line 54
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    throw v1
.end method

.method public f()Lcom/google/common/util/concurrent/t1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/media3/exoplayer/source/f2;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/a5;->h:Z

    .line 6
    if-eqz v1, :cond_0

    .line 8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 10
    const-string v2, "Retriever is released."

    .line 12
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-static {v1}, Lcom/google/common/util/concurrent/h1;->n(Ljava/lang/Throwable;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    monitor-exit v0

    .line 20
    return-object v1

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/a5;->g()V

    .line 26
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Landroidx/media3/exoplayer/a5;->e:Ljava/util/List;

    .line 32
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    iget-object v2, p0, Landroidx/media3/exoplayer/a5;->f:Lcom/google/common/util/concurrent/m2;

    .line 37
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    new-instance v3, Landroidx/media3/exoplayer/a5$a;

    .line 42
    invoke-direct {v3, p0, v1}, Landroidx/media3/exoplayer/a5$a;-><init>(Landroidx/media3/exoplayer/a5;Lcom/google/common/util/concurrent/m2;)V

    .line 45
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 48
    move-result-object v4

    .line 49
    invoke-static {v2, v3, v4}, Lcom/google/common/util/concurrent/h1;->c(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/e1;Ljava/util/concurrent/Executor;)V

    .line 52
    monitor-exit v0

    .line 53
    return-object v1

    .line 54
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    throw v1
.end method
