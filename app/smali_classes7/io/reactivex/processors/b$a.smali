.class final Lio/reactivex/processors/b$a;
.super Ljava/util/concurrent/atomic/AtomicLong;
.source "BehaviorProcessor.java"

# interfaces
.implements Lorg/reactivestreams/w;
.implements Lio/reactivex/internal/util/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/processors/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "Lorg/reactivestreams/w;",
        "Lio/reactivex/internal/util/a$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field private static final i:J = 0x2db3b5785ea03c8eL


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final b:Lio/reactivex/processors/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/processors/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field c:Z

.field d:Z

.field e:Lio/reactivex/internal/util/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/util/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field f:Z

.field volatile g:Z

.field h:J


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lio/reactivex/processors/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;",
            "Lio/reactivex/processors/b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/processors/b$a;->a:Lorg/reactivestreams/v;

    .line 6
    iput-object p2, p0, Lio/reactivex/processors/b$a;->b:Lio/reactivex/processors/b;

    .line 8
    return-void
.end method


# virtual methods
.method a()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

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
    goto :goto_2

    .line 15
    :cond_1
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->c:Z

    .line 17
    if-eqz v0, :cond_2

    .line 19
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :cond_2
    iget-object v0, p0, Lio/reactivex/processors/b$a;->b:Lio/reactivex/processors/b;

    .line 23
    iget-object v1, v0, Lio/reactivex/processors/b;->c:Ljava/util/concurrent/locks/Lock;

    .line 25
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 28
    iget-wide v2, v0, Lio/reactivex/processors/b;->g:J

    .line 30
    iput-wide v2, p0, Lio/reactivex/processors/b$a;->h:J

    .line 32
    iget-object v0, v0, Lio/reactivex/processors/b;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 41
    const/4 v1, 0x1

    .line 42
    if-eqz v0, :cond_3

    .line 44
    move v2, v1

    .line 45
    goto :goto_0

    .line 46
    :cond_3
    const/4 v2, 0x0

    .line 47
    :goto_0
    iput-boolean v2, p0, Lio/reactivex/processors/b$a;->d:Z

    .line 49
    iput-boolean v1, p0, Lio/reactivex/processors/b$a;->c:Z

    .line 51
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    if-eqz v0, :cond_5

    .line 54
    invoke-virtual {p0, v0}, Lio/reactivex/processors/b$a;->test(Ljava/lang/Object;)Z

    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_4

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {p0}, Lio/reactivex/processors/b$a;->b()V

    .line 64
    :cond_5
    :goto_1
    return-void

    .line 65
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    throw v0
.end method

.method b()V
    .locals 2

    .prologue
    .line 1
    :goto_0
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lio/reactivex/processors/b$a;->e:Lio/reactivex/internal/util/a;

    .line 9
    if-nez v0, :cond_1

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lio/reactivex/processors/b$a;->d:Z

    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, Lio/reactivex/processors/b$a;->e:Lio/reactivex/internal/util/a;

    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {v0, p0}, Lio/reactivex/internal/util/a;->d(Lio/reactivex/internal/util/a$a;)V

    .line 25
    goto :goto_0

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw v0
.end method

.method c(Ljava/lang/Object;J)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->f:Z

    .line 8
    if-nez v0, :cond_5

    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

    .line 13
    if-eqz v0, :cond_1

    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-wide v0, p0, Lio/reactivex/processors/b$a;->h:J

    .line 21
    cmp-long p2, v0, p2

    .line 23
    if-nez p2, :cond_2

    .line 25
    monitor-exit p0

    .line 26
    return-void

    .line 27
    :cond_2
    iget-boolean p2, p0, Lio/reactivex/processors/b$a;->d:Z

    .line 29
    if-eqz p2, :cond_4

    .line 31
    iget-object p2, p0, Lio/reactivex/processors/b$a;->e:Lio/reactivex/internal/util/a;

    .line 33
    if-nez p2, :cond_3

    .line 35
    new-instance p2, Lio/reactivex/internal/util/a;

    .line 37
    const/4 p3, 0x4

    .line 38
    invoke-direct {p2, p3}, Lio/reactivex/internal/util/a;-><init>(I)V

    .line 41
    iput-object p2, p0, Lio/reactivex/processors/b$a;->e:Lio/reactivex/internal/util/a;

    .line 43
    :cond_3
    invoke-virtual {p2, p1}, Lio/reactivex/internal/util/a;->c(Ljava/lang/Object;)V

    .line 46
    monitor-exit p0

    .line 47
    return-void

    .line 48
    :cond_4
    const/4 p2, 0x1

    .line 49
    iput-boolean p2, p0, Lio/reactivex/processors/b$a;->c:Z

    .line 51
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    iput-boolean p2, p0, Lio/reactivex/processors/b$a;->f:Z

    .line 54
    goto :goto_1

    .line 55
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw p1

    .line 57
    :cond_5
    :goto_1
    invoke-virtual {p0, p1}, Lio/reactivex/processors/b$a;->test(Ljava/lang/Object;)Z

    .line 60
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/processors/b$a;->b:Lio/reactivex/processors/b;

    .line 10
    invoke-virtual {v0, p0}, Lio/reactivex/processors/b;->q(Lio/reactivex/processors/b$a;)V

    .line 13
    :cond_0
    return-void
.end method

.method public d()Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public request(J)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1, p2}, Lio/reactivex/internal/subscriptions/j;->j(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 10
    :cond_0
    return-void
.end method

.method public test(Ljava/lang/Object;)Z
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/b$a;->g:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {p1}, Lio/reactivex/internal/util/q;->l(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object p1, p0, Lio/reactivex/processors/b$a;->a:Lorg/reactivestreams/v;

    .line 15
    invoke-interface {p1}, Lorg/reactivestreams/v;->onComplete()V

    .line 18
    return v1

    .line 19
    :cond_1
    invoke-static {p1}, Lio/reactivex/internal/util/q;->n(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    iget-object v0, p0, Lio/reactivex/processors/b$a;->a:Lorg/reactivestreams/v;

    .line 27
    invoke-static {p1}, Lio/reactivex/internal/util/q;->i(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 34
    return v1

    .line 35
    :cond_2
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 38
    move-result-wide v2

    .line 39
    const-wide/16 v4, 0x0

    .line 41
    cmp-long v0, v2, v4

    .line 43
    if-eqz v0, :cond_4

    .line 45
    iget-object v0, p0, Lio/reactivex/processors/b$a;->a:Lorg/reactivestreams/v;

    .line 47
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 50
    const-wide v0, 0x7fffffffffffffffL

    .line 55
    cmp-long p1, v2, v0

    .line 57
    if-eqz p1, :cond_3

    .line 59
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 62
    :cond_3
    const/4 p1, 0x0

    .line 63
    return p1

    .line 64
    :cond_4
    invoke-virtual {p0}, Lio/reactivex/processors/b$a;->cancel()V

    .line 67
    iget-object p1, p0, Lio/reactivex/processors/b$a;->a:Lorg/reactivestreams/v;

    .line 69
    new-instance v0, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 71
    const-string v2, "Could not deliver value due to lack of requests"

    .line 73
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 76
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 79
    return v1
.end method
