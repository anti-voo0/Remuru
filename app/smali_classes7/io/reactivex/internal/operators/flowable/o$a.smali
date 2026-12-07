.class final Lio/reactivex/internal/operators/flowable/o$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableBufferBoundary.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/o$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "C::",
        "Ljava/util/Collection<",
        "-TT;>;Open:",
        "Ljava/lang/Object;",
        "Close:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;"
    }
.end annotation


# static fields
.field private static final o:J = -0x757ec2d16eaff404L


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TC;>;"
        }
    .end annotation
.end field

.field final b:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TC;>;"
        }
    .end annotation
.end field

.field final c:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "+TOpen;>;"
        }
    .end annotation
.end field

.field final d:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TOpen;+",
            "Lorg/reactivestreams/u<",
            "+TClose;>;>;"
        }
    .end annotation
.end field

.field final e:Lio/reactivex/disposables/b;

.field final f:Ljava/util/concurrent/atomic/AtomicLong;

.field final g:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lorg/reactivestreams/w;",
            ">;"
        }
    .end annotation
.end field

.field final h:Lio/reactivex/internal/util/c;

.field volatile i:Z

.field final j:Lio/reactivex/internal/queue/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/queue/c<",
            "TC;>;"
        }
    .end annotation
.end field

.field volatile k:Z

.field l:J

.field m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "TC;>;"
        }
    .end annotation
.end field

.field n:J


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lorg/reactivestreams/u;Lqb/o;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TC;>;",
            "Lorg/reactivestreams/u<",
            "+TOpen;>;",
            "Lqb/o<",
            "-TOpen;+",
            "Lorg/reactivestreams/u<",
            "+TClose;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TC;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->a:Lorg/reactivestreams/v;

    .line 6
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/o$a;->b:Ljava/util/concurrent/Callable;

    .line 8
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/o$a;->c:Lorg/reactivestreams/u;

    .line 10
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/o$a;->d:Lqb/o;

    .line 12
    new-instance p1, Lio/reactivex/internal/queue/c;

    .line 14
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 17
    move-result p2

    .line 18
    invoke-direct {p1, p2}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 21
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->j:Lio/reactivex/internal/queue/c;

    .line 23
    new-instance p1, Lio/reactivex/disposables/b;

    .line 25
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 28
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 30
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 32
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 35
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 37
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 42
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 46
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 49
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 51
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 53
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 56
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->h:Lio/reactivex/internal/util/c;

    .line 58
    return-void
.end method


# virtual methods
.method a(Lio/reactivex/disposables/c;Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 8
    invoke-virtual {v0, p1}, Lio/reactivex/disposables/b;->b(Lio/reactivex/disposables/c;)Z

    .line 11
    invoke-virtual {p0, p2}, Lio/reactivex/internal/operators/flowable/o$a;->onError(Ljava/lang/Throwable;)V

    .line 14
    return-void
.end method

.method b(Lio/reactivex/internal/operators/flowable/o$b;J)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/o$b<",
            "TT;TC;>;J)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/disposables/b;->b(Lio/reactivex/disposables/c;)Z

    .line 6
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 8
    invoke-virtual {p1}, Lio/reactivex/disposables/b;->g()I

    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x1

    .line 13
    if-nez p1, :cond_0

    .line 15
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 20
    move p1, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    monitor-enter p0

    .line 24
    :try_start_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 26
    if-nez v1, :cond_1

    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/o$a;->j:Lio/reactivex/internal/queue/c;

    .line 34
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    move-result-object p2

    .line 38
    invoke-interface {v1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {v2, p2}, Lio/reactivex/internal/queue/c;->offer(Ljava/lang/Object;)Z

    .line 45
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    if-eqz p1, :cond_2

    .line 48
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->i:Z

    .line 50
    :cond_2
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/o$a;->c()V

    .line 53
    return-void

    .line 54
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw p1
.end method

.method c()V
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_3

    .line 9
    :cond_0
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->n:J

    .line 11
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/o$a;->a:Lorg/reactivestreams/v;

    .line 13
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/o$a;->j:Lio/reactivex/internal/queue/c;

    .line 15
    const/4 v4, 0x1

    .line 16
    move v5, v4

    .line 17
    :cond_1
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/o$a;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 22
    move-result-wide v6

    .line 23
    :goto_0
    cmp-long v8, v0, v6

    .line 25
    if-eqz v8, :cond_7

    .line 27
    iget-boolean v9, p0, Lio/reactivex/internal/operators/flowable/o$a;->k:Z

    .line 29
    if-eqz v9, :cond_2

    .line 31
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->clear()V

    .line 34
    return-void

    .line 35
    :cond_2
    iget-boolean v9, p0, Lio/reactivex/internal/operators/flowable/o$a;->i:Z

    .line 37
    if-eqz v9, :cond_3

    .line 39
    iget-object v10, p0, Lio/reactivex/internal/operators/flowable/o$a;->h:Lio/reactivex/internal/util/c;

    .line 41
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 44
    move-result-object v10

    .line 45
    if-eqz v10, :cond_3

    .line 47
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->clear()V

    .line 50
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->h:Lio/reactivex/internal/util/c;

    .line 52
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 55
    return-void

    .line 56
    :cond_3
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 59
    move-result-object v10

    .line 60
    check-cast v10, Ljava/util/Collection;

    .line 62
    if-nez v10, :cond_4

    .line 64
    move v11, v4

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    const/4 v11, 0x0

    .line 67
    :goto_1
    if-eqz v9, :cond_5

    .line 69
    if-eqz v11, :cond_5

    .line 71
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 74
    return-void

    .line 75
    :cond_5
    if-eqz v11, :cond_6

    .line 77
    goto :goto_2

    .line 78
    :cond_6
    invoke-interface {v2, v10}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 81
    const-wide/16 v8, 0x1

    .line 83
    add-long/2addr v0, v8

    .line 84
    goto :goto_0

    .line 85
    :cond_7
    :goto_2
    if-nez v8, :cond_a

    .line 87
    iget-boolean v6, p0, Lio/reactivex/internal/operators/flowable/o$a;->k:Z

    .line 89
    if-eqz v6, :cond_8

    .line 91
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->clear()V

    .line 94
    return-void

    .line 95
    :cond_8
    iget-boolean v6, p0, Lio/reactivex/internal/operators/flowable/o$a;->i:Z

    .line 97
    if-eqz v6, :cond_a

    .line 99
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/o$a;->h:Lio/reactivex/internal/util/c;

    .line 101
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 104
    move-result-object v6

    .line 105
    if-eqz v6, :cond_9

    .line 107
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->clear()V

    .line 110
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->h:Lio/reactivex/internal/util/c;

    .line 112
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 115
    return-void

    .line 116
    :cond_9
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->isEmpty()Z

    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_a

    .line 122
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 125
    return-void

    .line 126
    :cond_a
    iput-wide v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->n:J

    .line 128
    neg-int v5, v5

    .line 129
    invoke-virtual {p0, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 132
    move-result v5

    .line 133
    if-nez v5, :cond_1

    .line 135
    :goto_3
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->k:Z

    .line 12
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 14
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 17
    monitor-enter p0

    .line 18
    const/4 v0, 0x0

    .line 19
    :try_start_0
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->j:Lio/reactivex/internal/queue/c;

    .line 30
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw v0

    .line 37
    :cond_0
    return-void
.end method

.method d(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TOpen;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->b:Ljava/util/concurrent/Callable;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The bufferSupplier returned a null Collection"

    .line 9
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    check-cast v0, Ljava/util/Collection;

    .line 14
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/o$a;->d:Lqb/o;

    .line 16
    invoke-interface {v1, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    const-string v1, "The bufferClose returned a null Publisher"

    .line 22
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    check-cast p1, Lorg/reactivestreams/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 27
    iget-wide v1, p0, Lio/reactivex/internal/operators/flowable/o$a;->l:J

    .line 29
    const-wide/16 v3, 0x1

    .line 31
    add-long/2addr v3, v1

    .line 32
    iput-wide v3, p0, Lio/reactivex/internal/operators/flowable/o$a;->l:J

    .line 34
    monitor-enter p0

    .line 35
    :try_start_1
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 37
    if-nez v3, :cond_0

    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    move-result-object v4

    .line 47
    invoke-interface {v3, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    new-instance v0, Lio/reactivex/internal/operators/flowable/o$b;

    .line 53
    invoke-direct {v0, p0, v1, v2}, Lio/reactivex/internal/operators/flowable/o$b;-><init>(Lio/reactivex/internal/operators/flowable/o$a;J)V

    .line 56
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 58
    invoke-virtual {v1, v0}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 61
    invoke-interface {p1, v0}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 64
    return-void

    .line 65
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    throw p1

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 71
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 73
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 76
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/o$a;->onError(Ljava/lang/Throwable;)V

    .line 79
    return-void
.end method

.method e(Lio/reactivex/internal/operators/flowable/o$a$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/o$a$a<",
            "TOpen;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/disposables/b;->b(Lio/reactivex/disposables/c;)Z

    .line 6
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 8
    invoke-virtual {p1}, Lio/reactivex/disposables/b;->g()I

    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->i:Z

    .line 22
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/o$a;->c()V

    .line 25
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 9
    if-nez v0, :cond_0

    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/Collection;

    .line 35
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/o$a;->j:Lio/reactivex/internal/queue/c;

    .line 37
    invoke-virtual {v2, v1}, Lio/reactivex/internal/queue/c;->offer(Ljava/lang/Object;)Z

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 44
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    const/4 v0, 0x1

    .line 46
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->i:Z

    .line 48
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/o$a;->c()V

    .line 51
    return-void

    .line 52
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->h:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 14
    invoke-virtual {p1}, Lio/reactivex/disposables/b;->dispose()V

    .line 17
    monitor-enter p0

    .line 18
    const/4 p1, 0x0

    .line 19
    :try_start_0
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/o$a;->i:Z

    .line 25
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/o$a;->c()V

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1

    .line 32
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 35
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->m:Ljava/util/Map;

    .line 4
    if-nez v0, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/util/Collection;

    .line 30
    invoke-interface {v1, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p1
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->h(Ljava/util/concurrent/atomic/AtomicReference;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Lio/reactivex/internal/operators/flowable/o$a$a;

    .line 11
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/o$a$a;-><init>(Lio/reactivex/internal/operators/flowable/o$a;)V

    .line 14
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/o$a;->e:Lio/reactivex/disposables/b;

    .line 16
    invoke-virtual {v1, v0}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 19
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/o$a;->c:Lorg/reactivestreams/u;

    .line 21
    invoke-interface {v1, v0}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 24
    const-wide v0, 0x7fffffffffffffffL

    .line 29
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 32
    :cond_0
    return-void
.end method

.method public request(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/o$a;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/o$a;->c()V

    .line 9
    return-void
.end method
