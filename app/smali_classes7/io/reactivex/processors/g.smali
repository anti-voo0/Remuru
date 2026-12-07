.class final Lio/reactivex/processors/g;
.super Lio/reactivex/processors/c;
.source "SerializedProcessor.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/processors/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/processors/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/processors/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field b:Z

.field c:Lio/reactivex/internal/util/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/util/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field volatile d:Z


# direct methods
.method constructor <init>(Lio/reactivex/processors/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/processors/c<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 6
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/Throwable;
    .locals 1
    .annotation build Lpb/g;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/processors/c;->d()Ljava/lang/Throwable;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/processors/c;->e()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/processors/c;->f()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/processors/c;->g()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method i()V
    .locals 2

    .prologue
    .line 1
    :goto_0
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lio/reactivex/processors/g;->b:Z

    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    iput-object v1, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    iget-object v1, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 19
    invoke-virtual {v0, v1}, Lio/reactivex/internal/util/a;->b(Lorg/reactivestreams/v;)Z

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method

.method public onComplete()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 9
    if-eqz v0, :cond_1

    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 18
    iget-boolean v1, p0, Lio/reactivex/processors/g;->b:Z

    .line 20
    if-eqz v1, :cond_3

    .line 22
    iget-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 24
    if-nez v0, :cond_2

    .line 26
    new-instance v0, Lio/reactivex/internal/util/a;

    .line 28
    const/4 v1, 0x4

    .line 29
    invoke-direct {v0, v1}, Lio/reactivex/internal/util/a;-><init>(I)V

    .line 32
    iput-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 34
    :cond_2
    sget-object v1, Lio/reactivex/internal/util/q;->COMPLETE:Lio/reactivex/internal/util/q;

    .line 36
    invoke-virtual {v0, v1}, Lio/reactivex/internal/util/a;->c(Ljava/lang/Object;)V

    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :cond_3
    iput-boolean v0, p0, Lio/reactivex/processors/g;->b:Z

    .line 43
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 46
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 49
    return-void

    .line 50
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    monitor-enter p0

    .line 10
    :try_start_0
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iput-boolean v1, p0, Lio/reactivex/processors/g;->d:Z

    .line 18
    iget-boolean v0, p0, Lio/reactivex/processors/g;->b:Z

    .line 20
    if-eqz v0, :cond_3

    .line 22
    iget-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 24
    if-nez v0, :cond_2

    .line 26
    new-instance v0, Lio/reactivex/internal/util/a;

    .line 28
    const/4 v1, 0x4

    .line 29
    invoke-direct {v0, v1}, Lio/reactivex/internal/util/a;-><init>(I)V

    .line 32
    iput-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_0
    invoke-static {p1}, Lio/reactivex/internal/util/q;->g(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Lio/reactivex/internal/util/a;->f(Ljava/lang/Object;)V

    .line 44
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :cond_3
    iput-boolean v1, p0, Lio/reactivex/processors/g;->b:Z

    .line 48
    const/4 v1, 0x0

    .line 49
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    if-eqz v1, :cond_4

    .line 52
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 55
    return-void

    .line 56
    :cond_4
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 58
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 61
    return-void

    .line 62
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    throw p1
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 9
    if-eqz v0, :cond_1

    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget-boolean v0, p0, Lio/reactivex/processors/g;->b:Z

    .line 17
    if-eqz v0, :cond_3

    .line 19
    iget-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 21
    if-nez v0, :cond_2

    .line 23
    new-instance v0, Lio/reactivex/internal/util/a;

    .line 25
    const/4 v1, 0x4

    .line 26
    invoke-direct {v0, v1}, Lio/reactivex/internal/util/a;-><init>(I)V

    .line 29
    iput-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 31
    :cond_2
    invoke-virtual {v0, p1}, Lio/reactivex/internal/util/a;->c(Ljava/lang/Object;)V

    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :cond_3
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lio/reactivex/processors/g;->b:Z

    .line 39
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 42
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 45
    invoke-virtual {p0}, Lio/reactivex/processors/g;->i()V

    .line 48
    return-void

    .line 49
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    throw p1
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_3

    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lio/reactivex/processors/g;->d:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-boolean v0, p0, Lio/reactivex/processors/g;->b:Z

    .line 14
    if-eqz v0, :cond_2

    .line 16
    iget-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 18
    if-nez v0, :cond_1

    .line 20
    new-instance v0, Lio/reactivex/internal/util/a;

    .line 22
    const/4 v1, 0x4

    .line 23
    invoke-direct {v0, v1}, Lio/reactivex/internal/util/a;-><init>(I)V

    .line 26
    iput-object v0, p0, Lio/reactivex/processors/g;->c:Lio/reactivex/internal/util/a;

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    :goto_0
    invoke-static {p1}, Lio/reactivex/internal/util/q;->q(Lorg/reactivestreams/w;)Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Lio/reactivex/internal/util/a;->c(Ljava/lang/Object;)V

    .line 38
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :cond_2
    iput-boolean v1, p0, Lio/reactivex/processors/g;->b:Z

    .line 42
    const/4 v1, 0x0

    .line 43
    :goto_1
    monitor-exit p0

    .line 44
    goto :goto_3

    .line 45
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p1

    .line 47
    :cond_3
    :goto_3
    if-eqz v1, :cond_4

    .line 49
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 52
    return-void

    .line 53
    :cond_4
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 55
    invoke-interface {v0, p1}, Lio/reactivex/q;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 58
    invoke-virtual {p0}, Lio/reactivex/processors/g;->i()V

    .line 61
    return-void
.end method

.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/g;->a:Lio/reactivex/processors/c;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/l;->subscribe(Lorg/reactivestreams/v;)V

    .line 6
    return-void
.end method
