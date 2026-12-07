.class final Lio/reactivex/internal/operators/flowable/r$a;
.super Lio/reactivex/internal/subscribers/n;
.source "FlowableBufferTimed.java"

# interfaces
.implements Lorg/reactivestreams/w;
.implements Ljava/lang/Runnable;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "Lio/reactivex/internal/subscribers/n<",
        "TT;TU;TU;>;",
        "Lorg/reactivestreams/w;",
        "Ljava/lang/Runnable;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# instance fields
.field final D2:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field

.field final E2:J

.field final F2:Ljava/util/concurrent/TimeUnit;

.field final G2:I

.field final H2:Z

.field final I2:Lio/reactivex/j0$c;

.field J2:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field

.field K2:Lio/reactivex/disposables/c;

.field L2:Lorg/reactivestreams/w;

.field M2:J

.field N2:J


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;IZLio/reactivex/j0$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TU;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "IZ",
            "Lio/reactivex/j0$c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/queue/a;

    .line 3
    invoke-direct {v0}, Lio/reactivex/internal/queue/a;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Lio/reactivex/internal/subscribers/n;-><init>(Lorg/reactivestreams/v;Lrb/n;)V

    .line 9
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/r$a;->D2:Ljava/util/concurrent/Callable;

    .line 11
    iput-wide p3, p0, Lio/reactivex/internal/operators/flowable/r$a;->E2:J

    .line 13
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/r$a;->F2:Ljava/util/concurrent/TimeUnit;

    .line 15
    iput p6, p0, Lio/reactivex/internal/operators/flowable/r$a;->G2:I

    .line 17
    iput-boolean p7, p0, Lio/reactivex/internal/operators/flowable/r$a;->H2:Z

    .line 19
    iput-object p8, p0, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 21
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/subscribers/n;->A2:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/subscribers/n;->A2:Z

    .line 8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/r$a;->dispose()V

    .line 11
    :cond_0
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->L2:Lorg/reactivestreams/w;

    .line 8
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 13
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
.end method

.method public e(Lorg/reactivestreams/v;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 3
    invoke-interface {p1, p2}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 3
    invoke-interface {v0}, Lio/reactivex/disposables/c;->isDisposed()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j(Lorg/reactivestreams/v;Ljava/util/Collection;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TU;>;TU;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public onComplete()V
    .locals 3

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v1, p0, Lio/reactivex/internal/subscribers/n;->z2:Lrb/n;

    .line 12
    invoke-interface {v1, v0}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lio/reactivex/internal/subscribers/n;->B2:Z

    .line 18
    invoke-virtual {p0}, Lio/reactivex/internal/subscribers/n;->b()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->z2:Lrb/n;

    .line 26
    iget-object v1, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static {v0, v1, v2, p0, p0}, Lio/reactivex/internal/util/v;->e(Lrb/n;Lorg/reactivestreams/v;ZLio/reactivex/disposables/c;Lio/reactivex/internal/util/u;)V

    .line 32
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 34
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 37
    :cond_1
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 8
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 13
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p1
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 4
    if-nez v0, :cond_0

    .line 6
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    move-object p1, v0

    .line 10
    move-object v1, p0

    .line 11
    goto/16 :goto_2

    .line 13
    :cond_0
    :try_start_2
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 19
    move-result p1

    .line 20
    iget v1, p0, Lio/reactivex/internal/operators/flowable/r$a;->G2:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 22
    if-ge p1, v1, :cond_1

    .line 24
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 25
    return-void

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    :try_start_4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 29
    iget-wide v1, p0, Lio/reactivex/internal/operators/flowable/r$a;->M2:J

    .line 31
    const-wide/16 v3, 0x1

    .line 33
    add-long/2addr v1, v3

    .line 34
    iput-wide v1, p0, Lio/reactivex/internal/operators/flowable/r$a;->M2:J

    .line 36
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 37
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->H2:Z

    .line 39
    if-eqz p1, :cond_2

    .line 41
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->K2:Lio/reactivex/disposables/c;

    .line 43
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 46
    :cond_2
    const/4 p1, 0x0

    .line 47
    invoke-virtual {p0, v0, p1, p0}, Lio/reactivex/internal/subscribers/n;->h(Ljava/lang/Object;ZLio/reactivex/disposables/c;)V

    .line 50
    :try_start_5
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->D2:Ljava/util/concurrent/Callable;

    .line 52
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    const-string v0, "The supplied buffer is null"

    .line 58
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    check-cast p1, Ljava/util/Collection;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 63
    monitor-enter p0

    .line 64
    :try_start_6
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 66
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->N2:J

    .line 68
    add-long/2addr v0, v3

    .line 69
    iput-wide v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->N2:J

    .line 71
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 72
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->H2:Z

    .line 74
    if-eqz p1, :cond_3

    .line 76
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 78
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/r$a;->E2:J

    .line 80
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/r$a;->F2:Ljava/util/concurrent/TimeUnit;

    .line 82
    move-wide v4, v2

    .line 83
    move-object v1, p0

    .line 84
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 87
    move-result-object p1

    .line 88
    iput-object p1, v1, Lio/reactivex/internal/operators/flowable/r$a;->K2:Lio/reactivex/disposables/c;

    .line 90
    return-void

    .line 91
    :cond_3
    move-object v1, p0

    .line 92
    return-void

    .line 93
    :catchall_1
    move-exception v0

    .line 94
    move-object v1, p0

    .line 95
    :goto_0
    move-object p1, v0

    .line 96
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 97
    throw p1

    .line 98
    :catchall_2
    move-exception v0

    .line 99
    goto :goto_0

    .line 100
    :catchall_3
    move-exception v0

    .line 101
    move-object v1, p0

    .line 102
    move-object p1, v0

    .line 103
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 106
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/r$a;->cancel()V

    .line 109
    iget-object v0, v1, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 111
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 114
    return-void

    .line 115
    :catchall_4
    move-exception v0

    .line 116
    move-object v1, p0

    .line 117
    :goto_1
    move-object p1, v0

    .line 118
    :goto_2
    :try_start_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 119
    throw p1

    .line 120
    :catchall_5
    move-exception v0

    .line 121
    goto :goto_1
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->L2:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/r$a;->L2:Lorg/reactivestreams/w;

    .line 12
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->D2:Ljava/util/concurrent/Callable;

    .line 14
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    const-string v1, "The supplied buffer is null"

    .line 20
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 27
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 29
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 32
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 34
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/r$a;->E2:J

    .line 36
    iget-object v7, p0, Lio/reactivex/internal/operators/flowable/r$a;->F2:Ljava/util/concurrent/TimeUnit;

    .line 38
    move-wide v5, v3

    .line 39
    move-object v2, p0

    .line 40
    invoke-virtual/range {v1 .. v7}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 43
    move-result-object v0

    .line 44
    iput-object v0, v2, Lio/reactivex/internal/operators/flowable/r$a;->K2:Lio/reactivex/disposables/c;

    .line 46
    const-wide v0, 0x7fffffffffffffffL

    .line 51
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    move-object v2, p0

    .line 57
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 60
    iget-object v1, v2, Lio/reactivex/internal/operators/flowable/r$a;->I2:Lio/reactivex/j0$c;

    .line 62
    invoke-interface {v1}, Lio/reactivex/disposables/c;->dispose()V

    .line 65
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 68
    iget-object p1, v2, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 70
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/v;)V

    .line 73
    return-void
.end method

.method public request(J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lio/reactivex/internal/subscribers/n;->i(J)V

    .line 4
    return-void
.end method

.method public run()V
    .locals 6

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->D2:Ljava/util/concurrent/Callable;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The supplied buffer is null"

    .line 9
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    monitor-enter p0

    .line 15
    :try_start_1
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/r$a;->M2:J

    .line 21
    iget-wide v4, p0, Lio/reactivex/internal/operators/flowable/r$a;->N2:J

    .line 23
    cmp-long v2, v2, v4

    .line 25
    if-eqz v2, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/r$a;->J2:Ljava/util/Collection;

    .line 30
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, v1, v0, p0}, Lio/reactivex/internal/subscribers/n;->h(Ljava/lang/Object;ZLio/reactivex/disposables/c;)V

    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    :try_start_2
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :goto_1
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    throw v0

    .line 42
    :catchall_1
    move-exception v0

    .line 43
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 46
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/r$a;->cancel()V

    .line 49
    iget-object v1, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 51
    invoke-interface {v1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 54
    return-void
.end method
