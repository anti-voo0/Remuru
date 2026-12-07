.class final Lio/reactivex/internal/operators/observable/q$c;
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
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/q$c$b;,
        Lio/reactivex/internal/operators/observable/q$c$a;
    }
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

.field final X:J

.field final Y:Ljava/util/concurrent/TimeUnit;

.field final Z:Lio/reactivex/j0$c;

.field final p0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TU;>;"
        }
    .end annotation
.end field

.field p1:Lio/reactivex/disposables/c;


# direct methods
.method constructor <init>(Lio/reactivex/i0;Ljava/util/concurrent/Callable;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TU;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;JJ",
            "Ljava/util/concurrent/TimeUnit;",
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
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/q$c;->M:Ljava/util/concurrent/Callable;

    .line 11
    iput-wide p3, p0, Lio/reactivex/internal/operators/observable/q$c;->Q:J

    .line 13
    iput-wide p5, p0, Lio/reactivex/internal/operators/observable/q$c;->X:J

    .line 15
    iput-object p7, p0, Lio/reactivex/internal/operators/observable/q$c;->Y:Ljava/util/concurrent/TimeUnit;

    .line 17
    iput-object p8, p0, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 19
    new-instance p1, Ljava/util/LinkedList;

    .line 21
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 24
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/q$c;->p0:Ljava/util/List;

    .line 26
    return-void
.end method

.method static synthetic i(Lio/reactivex/internal/operators/observable/q$c;Ljava/lang/Object;ZLio/reactivex/disposables/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lio/reactivex/internal/observers/v;->g(Ljava/lang/Object;ZLio/reactivex/disposables/c;)V

    .line 4
    return-void
.end method

.method static synthetic j(Lio/reactivex/internal/operators/observable/q$c;Ljava/lang/Object;ZLio/reactivex/disposables/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lio/reactivex/internal/observers/v;->g(Ljava/lang/Object;ZLio/reactivex/disposables/c;)V

    .line 4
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
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/q$c;->k()V

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->p1:Lio/reactivex/disposables/c;

    .line 13
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 16
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 18
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 21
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

.method k()V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->p0:Ljava/util/List;

    .line 4
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw v0
.end method

.method public onComplete()V
    .locals 6

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/q$c;->p0:Ljava/util/List;

    .line 6
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 9
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/q$c;->p0:Ljava/util/List;

    .line 11
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 14
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    move v3, v2

    .line 21
    :goto_0
    if-ge v3, v1, :cond_0

    .line 23
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 29
    check-cast v4, Ljava/util/Collection;

    .line 31
    iget-object v5, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 33
    invoke-interface {v5, v4}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 40
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 46
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 48
    iget-object v1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 50
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 52
    invoke-static {v0, v1, v2, v3, p0}, Lio/reactivex/internal/util/v;->d(Lrb/n;Lio/reactivex/i0;ZLio/reactivex/disposables/c;Lio/reactivex/internal/util/r;)V

    .line 55
    :cond_1
    return-void

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    throw v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/q$c;->k()V

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 9
    invoke-interface {v0, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 12
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 14
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 17
    return-void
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
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->p0:Ljava/util/List;

    .line 4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    move-result-object v0

    .line 8
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/util/Collection;

    .line 20
    invoke-interface {v1, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->p1:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/q$c;->p1:Lio/reactivex/disposables/c;

    .line 11
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->M:Ljava/util/concurrent/Callable;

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
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/q$c;->p0:Ljava/util/List;

    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    iget-object p1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 31
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 34
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 36
    iget-wide v3, p0, Lio/reactivex/internal/operators/observable/q$c;->X:J

    .line 38
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/q$c;->Y:Ljava/util/concurrent/TimeUnit;

    .line 40
    move-wide v5, v3

    .line 41
    move-object v2, p0

    .line 42
    invoke-virtual/range {v1 .. v7}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 45
    iget-object p1, v2, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 47
    new-instance v1, Lio/reactivex/internal/operators/observable/q$c$b;

    .line 49
    invoke-direct {v1, p0, v0}, Lio/reactivex/internal/operators/observable/q$c$b;-><init>(Lio/reactivex/internal/operators/observable/q$c;Ljava/util/Collection;)V

    .line 52
    iget-wide v3, v2, Lio/reactivex/internal/operators/observable/q$c;->Q:J

    .line 54
    iget-object v0, v2, Lio/reactivex/internal/operators/observable/q$c;->Y:Ljava/util/concurrent/TimeUnit;

    .line 56
    invoke-virtual {p1, v1, v3, v4, v0}, Lio/reactivex/j0$c;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    move-object v2, p0

    .line 62
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 65
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 68
    iget-object p1, v2, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 70
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->k(Ljava/lang/Throwable;Lio/reactivex/i0;)V

    .line 73
    iget-object p1, v2, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 75
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 78
    return-void

    .line 79
    :cond_0
    move-object v2, p0

    .line 80
    return-void
.end method

.method public run()V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->M:Ljava/util/concurrent/Callable;

    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    const-string v1, "The bufferSupplier returned a null buffer"

    .line 14
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    monitor-enter p0

    .line 20
    :try_start_1
    iget-boolean v1, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 22
    if-eqz v1, :cond_1

    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/q$c;->p0:Ljava/util/List;

    .line 30
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/q$c;->Z:Lio/reactivex/j0$c;

    .line 36
    new-instance v2, Lio/reactivex/internal/operators/observable/q$c$a;

    .line 38
    invoke-direct {v2, p0, v0}, Lio/reactivex/internal/operators/observable/q$c$a;-><init>(Lio/reactivex/internal/operators/observable/q$c;Ljava/util/Collection;)V

    .line 41
    iget-wide v3, p0, Lio/reactivex/internal/operators/observable/q$c;->Q:J

    .line 43
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q$c;->Y:Ljava/util/concurrent/TimeUnit;

    .line 45
    invoke-virtual {v1, v2, v3, v4, v0}, Lio/reactivex/j0$c;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 48
    return-void

    .line 49
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    throw v0

    .line 51
    :catchall_1
    move-exception v0

    .line 52
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 55
    iget-object v1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 57
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 60
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/q$c;->dispose()V

    .line 63
    return-void
.end method
