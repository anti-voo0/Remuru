.class final Lio/reactivex/internal/operators/observable/q$a;
.super Lio/reactivex/internal/observers/v;
.source "ObservableBufferTimed.java"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/q;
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
        "Lio/reactivex/internal/observers/v<",
        "TT;TU;TU;>;",
        "Ljava/lang/Runnable;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# instance fields
.field final M:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field

.field final Q:J

.field Q1:Lio/reactivex/disposables/c;

.field final X:Ljava/util/concurrent/TimeUnit;

.field final Y:I

.field final Z:Z

.field final p0:Lio/reactivex/j0$c;

.field p1:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field

.field p2:Lio/reactivex/disposables/c;

.field w2:J

.field x2:J


# direct methods
.method constructor <init>(Lio/reactivex/i0;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;IZLio/reactivex/j0$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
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
    invoke-direct {p0, p1, v0}, Lio/reactivex/internal/observers/v;-><init>(Lio/reactivex/i0;Lrb/n;)V

    .line 9
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/q$a;->M:Ljava/util/concurrent/Callable;

    .line 11
    iput-wide p3, p0, Lio/reactivex/internal/operators/observable/q$a;->Q:J

    .line 13
    iput-object p5, p0, Lio/reactivex/internal/operators/observable/q$a;->X:Ljava/util/concurrent/TimeUnit;

    .line 15
    iput p6, p0, Lio/reactivex/internal/operators/observable/q$a;->Y:I

    .line 17
    iput-boolean p7, p0, Lio/reactivex/internal/operators/observable/q$a;->Z:Z

    .line 19
    iput-object p8, p0, Lio/reactivex/internal/operators/observable/q$a;->p0:Lio/reactivex/j0$c;

    .line 21
    return-void
.end method


# virtual methods
.method public d(Lio/reactivex/i0;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 3
    invoke-interface {p1, p2}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p2:Lio/reactivex/disposables/c;

    .line 10
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p0:Lio/reactivex/j0$c;

    .line 15
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 18
    monitor-enter p0

    .line 19
    const/4 v0, 0x0

    .line 20
    :try_start_0
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw v0

    .line 27
    :cond_0
    return-void
.end method

.method public h(Lio/reactivex/i0;Ljava/util/Collection;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TU;>;TU;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 3
    return v0
.end method

.method public onComplete()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p0:Lio/reactivex/j0$c;

    .line 3
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 9
    const/4 v1, 0x0

    .line 10
    iput-object v1, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v1, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 17
    invoke-interface {v1, v0}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 23
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 31
    iget-object v1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static {v0, v1, v2, p0, p0}, Lio/reactivex/internal/util/v;->d(Lrb/n;Lio/reactivex/i0;ZLio/reactivex/disposables/c;Lio/reactivex/internal/util/r;)V

    .line 37
    :cond_0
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
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 8
    invoke-interface {v0, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/q$a;->p0:Lio/reactivex/j0$c;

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
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;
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
    iget v1, p0, Lio/reactivex/internal/operators/observable/q$a;->Y:I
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
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 29
    iget-wide v1, p0, Lio/reactivex/internal/operators/observable/q$a;->w2:J

    .line 31
    const-wide/16 v3, 0x1

    .line 33
    add-long/2addr v1, v3

    .line 34
    iput-wide v1, p0, Lio/reactivex/internal/operators/observable/q$a;->w2:J

    .line 36
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 37
    iget-boolean p1, p0, Lio/reactivex/internal/operators/observable/q$a;->Z:Z

    .line 39
    if-eqz p1, :cond_2

    .line 41
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/q$a;->Q1:Lio/reactivex/disposables/c;

    .line 43
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 46
    :cond_2
    const/4 p1, 0x0

    .line 47
    invoke-virtual {p0, v0, p1, p0}, Lio/reactivex/internal/observers/v;->g(Ljava/lang/Object;ZLio/reactivex/disposables/c;)V

    .line 50
    :try_start_5
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/q$a;->M:Ljava/util/concurrent/Callable;

    .line 52
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    const-string v0, "The buffer supplied is null"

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
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 66
    iget-wide v0, p0, Lio/reactivex/internal/operators/observable/q$a;->x2:J

    .line 68
    add-long/2addr v0, v3

    .line 69
    iput-wide v0, p0, Lio/reactivex/internal/operators/observable/q$a;->x2:J

    .line 71
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 72
    iget-boolean p1, p0, Lio/reactivex/internal/operators/observable/q$a;->Z:Z

    .line 74
    if-eqz p1, :cond_3

    .line 76
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p0:Lio/reactivex/j0$c;

    .line 78
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/q$a;->Q:J

    .line 80
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/q$a;->X:Ljava/util/concurrent/TimeUnit;

    .line 82
    move-wide v4, v2

    .line 83
    move-object v1, p0

    .line 84
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 87
    move-result-object p1

    .line 88
    iput-object p1, v1, Lio/reactivex/internal/operators/observable/q$a;->Q1:Lio/reactivex/disposables/c;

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
    iget-object v0, v1, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 108
    invoke-interface {v0, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 111
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/q$a;->dispose()V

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

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p2:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/q$a;->p2:Lio/reactivex/disposables/c;

    .line 11
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->M:Ljava/util/concurrent/Callable;

    .line 13
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    const-string v1, "The buffer supplied is null"

    .line 19
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 26
    iget-object p1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 28
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 31
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p0:Lio/reactivex/j0$c;

    .line 33
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/q$a;->Q:J

    .line 35
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/q$a;->X:Ljava/util/concurrent/TimeUnit;

    .line 37
    move-wide v4, v2

    .line 38
    move-object v1, p0

    .line 39
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 42
    move-result-object p1

    .line 43
    iput-object p1, v1, Lio/reactivex/internal/operators/observable/q$a;->Q1:Lio/reactivex/disposables/c;

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object v1, p0

    .line 48
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 51
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 54
    iget-object p1, v1, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 56
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->k(Ljava/lang/Throwable;Lio/reactivex/i0;)V

    .line 59
    iget-object p1, v1, Lio/reactivex/internal/operators/observable/q$a;->p0:Lio/reactivex/j0$c;

    .line 61
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 64
    return-void

    .line 65
    :cond_0
    move-object v1, p0

    .line 66
    return-void
.end method

.method public run()V
    .locals 6

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->M:Ljava/util/concurrent/Callable;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The bufferSupplier returned a null buffer"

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
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/q$a;->w2:J

    .line 21
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/q$a;->x2:J

    .line 23
    cmp-long v2, v2, v4

    .line 25
    if-eqz v2, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/q$a;->p1:Ljava/util/Collection;

    .line 30
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, v1, v0, p0}, Lio/reactivex/internal/observers/v;->g(Ljava/lang/Object;ZLio/reactivex/disposables/c;)V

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
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/q$a;->dispose()V

    .line 49
    iget-object v1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 51
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 54
    return-void
.end method
