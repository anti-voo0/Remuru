.class final Landroidx/media3/exoplayer/h$b;
.super Ljava/lang/Object;
.source "DefaultLoadControl.java"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private final a:Ljava/util/HashMap;
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroidx/media3/exoplayer/upstream/a;",
            "Landroidx/media3/exoplayer/analytics/j4;",
            ">;"
        }
    .end annotation
.end field

.field private b:Landroidx/media3/exoplayer/analytics/j4;
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation
.end field

.field final synthetic c:Landroidx/media3/exoplayer/h;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/h;Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Ljava/util/HashMap;

    .line 8
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/h$b;->a:Ljava/util/HashMap;

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/h$b;->b:Landroidx/media3/exoplayer/analytics/j4;

    .line 15
    return-void
.end method

.method private g(Landroidx/media3/exoplayer/upstream/a;)V
    .locals 1
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->a:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/analytics/j4;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 14
    invoke-static {v0}, Landroidx/media3/exoplayer/h;->x(Landroidx/media3/exoplayer/h;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroidx/media3/exoplayer/h$c;

    .line 24
    if-eqz p1, :cond_0

    .line 26
    invoke-virtual {p1}, Landroidx/media3/exoplayer/h$c;->a()V

    .line 29
    :cond_0
    return-void
.end method


# virtual methods
.method public declared-synchronized a()I
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 4
    iget-object v1, p0, Landroidx/media3/exoplayer/h$b;->b:Landroidx/media3/exoplayer/analytics/j4;

    .line 6
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/h;->y(Landroidx/media3/exoplayer/h;Landroidx/media3/exoplayer/analytics/j4;)I

    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method public declared-synchronized b(Landroidx/media3/exoplayer/upstream/b$a;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/upstream/b$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 4
    invoke-static {v0}, Landroidx/media3/exoplayer/h;->w(Landroidx/media3/exoplayer/h;)Landroidx/media3/exoplayer/upstream/i;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/upstream/i;->b(Landroidx/media3/exoplayer/upstream/b$a;)V

    .line 11
    :goto_0
    if-eqz p1, :cond_0

    .line 13
    invoke-interface {p1}, Landroidx/media3/exoplayer/upstream/b$a;->a()Landroidx/media3/exoplayer/upstream/a;

    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/h$b;->g(Landroidx/media3/exoplayer/upstream/a;)V

    .line 20
    invoke-interface {p1}, Landroidx/media3/exoplayer/upstream/b$a;->next()Landroidx/media3/exoplayer/upstream/b$a;

    .line 23
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw p1
.end method

.method public declared-synchronized c()Landroidx/media3/exoplayer/upstream/a;
    .locals 3

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 4
    invoke-static {v0}, Landroidx/media3/exoplayer/h;->w(Landroidx/media3/exoplayer/h;)Landroidx/media3/exoplayer/upstream/i;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/i;->c()Landroidx/media3/exoplayer/upstream/a;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/h$b;->a:Ljava/util/HashMap;

    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/h$b;->b:Landroidx/media3/exoplayer/analytics/j4;

    .line 16
    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iget-object v1, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 21
    invoke-static {v1}, Landroidx/media3/exoplayer/h;->x(Landroidx/media3/exoplayer/h;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Landroidx/media3/exoplayer/h$b;->b:Landroidx/media3/exoplayer/analytics/j4;

    .line 27
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroidx/media3/exoplayer/h$c;

    .line 33
    if-eqz v1, :cond_0

    .line 35
    invoke-virtual {v1}, Landroidx/media3/exoplayer/h$c;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    monitor-exit p0

    .line 42
    return-object v0

    .line 43
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw v0
.end method

.method public declared-synchronized d(Landroidx/media3/exoplayer/upstream/a;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 4
    invoke-static {v0}, Landroidx/media3/exoplayer/h;->w(Landroidx/media3/exoplayer/h;)Landroidx/media3/exoplayer/upstream/i;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/upstream/i;->d(Landroidx/media3/exoplayer/upstream/a;)V

    .line 11
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/h$b;->g(Landroidx/media3/exoplayer/upstream/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw p1
.end method

.method public declared-synchronized e(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/h$b;->b:Landroidx/media3/exoplayer/analytics/j4;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public declared-synchronized f()I
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 4
    invoke-static {v0}, Landroidx/media3/exoplayer/h;->w(Landroidx/media3/exoplayer/h;)Landroidx/media3/exoplayer/upstream/i;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/i;->f()I

    .line 11
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit p0

    .line 13
    return v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw v0
.end method

.method public declared-synchronized trim()V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/h$b;->c:Landroidx/media3/exoplayer/h;

    .line 4
    invoke-static {v0}, Landroidx/media3/exoplayer/h;->w(Landroidx/media3/exoplayer/h;)Landroidx/media3/exoplayer/upstream/i;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/i;->trim()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v0
.end method
