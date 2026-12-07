.class public final Lio/reactivex/internal/util/v;
.super Ljava/lang/Object;
.source "QueueDrainHelper.java"


# static fields
.field static final a:J = -0x8000000000000000L

.field static final b:J = 0x7fffffffffffffffL


# direct methods
.method private constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 6
    const-string v1, "No instances!"

    .line 8
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    throw v0
.end method

.method public static a(ZZLio/reactivex/i0;ZLrb/o;Lio/reactivex/disposables/c;Lio/reactivex/internal/util/r;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(ZZ",
            "Lio/reactivex/i0<",
            "*>;Z",
            "Lrb/o<",
            "*>;",
            "Lio/reactivex/disposables/c;",
            "Lio/reactivex/internal/util/r<",
            "TT;TU;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p6}, Lio/reactivex/internal/util/r;->cancelled()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-interface {p4}, Lrb/o;->clear()V

    .line 11
    invoke-interface {p5}, Lio/reactivex/disposables/c;->dispose()V

    .line 14
    return v1

    .line 15
    :cond_0
    if-eqz p0, :cond_7

    .line 17
    if-eqz p3, :cond_3

    .line 19
    if-eqz p1, :cond_7

    .line 21
    if-eqz p5, :cond_1

    .line 23
    invoke-interface {p5}, Lio/reactivex/disposables/c;->dispose()V

    .line 26
    :cond_1
    invoke-interface {p6}, Lio/reactivex/internal/util/r;->n()Ljava/lang/Throwable;

    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_2

    .line 32
    invoke-interface {p2, p0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 35
    return v1

    .line 36
    :cond_2
    invoke-interface {p2}, Lio/reactivex/i0;->onComplete()V

    .line 39
    return v1

    .line 40
    :cond_3
    invoke-interface {p6}, Lio/reactivex/internal/util/r;->n()Ljava/lang/Throwable;

    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_5

    .line 46
    invoke-interface {p4}, Lrb/o;->clear()V

    .line 49
    if-eqz p5, :cond_4

    .line 51
    invoke-interface {p5}, Lio/reactivex/disposables/c;->dispose()V

    .line 54
    :cond_4
    invoke-interface {p2, p0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 57
    return v1

    .line 58
    :cond_5
    if-eqz p1, :cond_7

    .line 60
    if-eqz p5, :cond_6

    .line 62
    invoke-interface {p5}, Lio/reactivex/disposables/c;->dispose()V

    .line 65
    :cond_6
    invoke-interface {p2}, Lio/reactivex/i0;->onComplete()V

    .line 68
    return v1

    .line 69
    :cond_7
    const/4 p0, 0x0

    .line 70
    return p0
.end method

.method public static b(ZZLorg/reactivestreams/v;ZLrb/o;Lio/reactivex/internal/util/u;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(ZZ",
            "Lorg/reactivestreams/v<",
            "*>;Z",
            "Lrb/o<",
            "*>;",
            "Lio/reactivex/internal/util/u<",
            "TT;TU;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p5}, Lio/reactivex/internal/util/u;->cancelled()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-interface {p4}, Lrb/o;->clear()V

    .line 11
    return v1

    .line 12
    :cond_0
    if-eqz p0, :cond_4

    .line 14
    if-eqz p3, :cond_2

    .line 16
    if-eqz p1, :cond_4

    .line 18
    invoke-interface {p5}, Lio/reactivex/internal/util/u;->n()Ljava/lang/Throwable;

    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_1

    .line 24
    invoke-interface {p2, p0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 27
    return v1

    .line 28
    :cond_1
    invoke-interface {p2}, Lorg/reactivestreams/v;->onComplete()V

    .line 31
    return v1

    .line 32
    :cond_2
    invoke-interface {p5}, Lio/reactivex/internal/util/u;->n()Ljava/lang/Throwable;

    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_3

    .line 38
    invoke-interface {p4}, Lrb/o;->clear()V

    .line 41
    invoke-interface {p2, p0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 44
    return v1

    .line 45
    :cond_3
    if-eqz p1, :cond_4

    .line 47
    invoke-interface {p2}, Lorg/reactivestreams/v;->onComplete()V

    .line 50
    return v1

    .line 51
    :cond_4
    const/4 p0, 0x0

    .line 52
    return p0
.end method

.method public static c(I)Lrb/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    if-gez p0, :cond_0

    .line 3
    new-instance v0, Lio/reactivex/internal/queue/c;

    .line 5
    neg-int p0, p0

    .line 6
    invoke-direct {v0, p0}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 12
    invoke-direct {v0, p0}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 15
    return-object v0
.end method

.method public static d(Lrb/n;Lio/reactivex/i0;ZLio/reactivex/disposables/c;Lio/reactivex/internal/util/r;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Lrb/n<",
            "TT;>;",
            "Lio/reactivex/i0<",
            "-TU;>;Z",
            "Lio/reactivex/disposables/c;",
            "Lio/reactivex/internal/util/r<",
            "TT;TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p4}, Lio/reactivex/internal/util/r;->c()Z

    .line 6
    move-result v2

    .line 7
    invoke-interface {p0}, Lrb/o;->isEmpty()Z

    .line 10
    move-result v3

    .line 11
    move-object v6, p0

    .line 12
    move-object v4, p1

    .line 13
    move v5, p2

    .line 14
    move-object v7, p3

    .line 15
    move-object v8, p4

    .line 16
    invoke-static/range {v2 .. v8}, Lio/reactivex/internal/util/v;->a(ZZLio/reactivex/i0;ZLrb/o;Lio/reactivex/disposables/c;Lio/reactivex/internal/util/r;)Z

    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 22
    goto :goto_3

    .line 23
    :cond_0
    :goto_1
    invoke-interface {v8}, Lio/reactivex/internal/util/r;->c()Z

    .line 26
    move-result v2

    .line 27
    invoke-interface {v6}, Lrb/n;->poll()Ljava/lang/Object;

    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_1

    .line 33
    move v3, v0

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    move v3, p1

    .line 37
    :goto_2
    invoke-static/range {v2 .. v8}, Lio/reactivex/internal/util/v;->a(ZZLio/reactivex/i0;ZLrb/o;Lio/reactivex/disposables/c;Lio/reactivex/internal/util/r;)Z

    .line 40
    move-result p1

    .line 41
    move p2, v3

    .line 42
    if-eqz p1, :cond_2

    .line 44
    goto :goto_3

    .line 45
    :cond_2
    if-eqz p2, :cond_4

    .line 47
    neg-int p0, v1

    .line 48
    invoke-interface {v8, p0}, Lio/reactivex/internal/util/r;->a(I)I

    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_3

    .line 54
    :goto_3
    return-void

    .line 55
    :cond_3
    move-object p1, v4

    .line 56
    move p2, v5

    .line 57
    move-object p0, v6

    .line 58
    move-object p3, v7

    .line 59
    move-object p4, v8

    .line 60
    goto :goto_0

    .line 61
    :cond_4
    invoke-interface {v8, v4, p0}, Lio/reactivex/internal/util/r;->d(Lio/reactivex/i0;Ljava/lang/Object;)V

    .line 64
    goto :goto_1
.end method

.method public static e(Lrb/n;Lorg/reactivestreams/v;ZLio/reactivex/disposables/c;Lio/reactivex/internal/util/u;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Lrb/n<",
            "TT;>;",
            "Lorg/reactivestreams/v<",
            "-TU;>;Z",
            "Lio/reactivex/disposables/c;",
            "Lio/reactivex/internal/util/u<",
            "TT;TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p4}, Lio/reactivex/internal/util/u;->c()Z

    .line 6
    move-result v2

    .line 7
    invoke-interface {p0}, Lrb/n;->poll()Ljava/lang/Object;

    .line 10
    move-result-object v8

    .line 11
    if-nez v8, :cond_0

    .line 13
    move v3, v0

    .line 14
    :goto_1
    move-object v6, p0

    .line 15
    move-object v4, p1

    .line 16
    move v5, p2

    .line 17
    move-object v7, p4

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    const/4 v3, 0x0

    .line 20
    goto :goto_1

    .line 21
    :goto_2
    invoke-static/range {v2 .. v7}, Lio/reactivex/internal/util/v;->b(ZZLorg/reactivestreams/v;ZLrb/o;Lio/reactivex/internal/util/u;)Z

    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_1

    .line 27
    if-eqz p3, :cond_2

    .line 29
    invoke-interface {p3}, Lio/reactivex/disposables/c;->dispose()V

    .line 32
    return-void

    .line 33
    :cond_1
    if-eqz v3, :cond_4

    .line 35
    neg-int p0, v1

    .line 36
    invoke-interface {v7, p0}, Lio/reactivex/internal/util/u;->a(I)I

    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_3

    .line 42
    :cond_2
    return-void

    .line 43
    :cond_3
    :goto_3
    move-object p1, v4

    .line 44
    move p2, v5

    .line 45
    move-object p0, v6

    .line 46
    move-object p4, v7

    .line 47
    goto :goto_0

    .line 48
    :cond_4
    invoke-interface {v7}, Lio/reactivex/internal/util/u;->requested()J

    .line 51
    move-result-wide p0

    .line 52
    const-wide/16 v2, 0x0

    .line 54
    cmp-long p2, p0, v2

    .line 56
    if-eqz p2, :cond_5

    .line 58
    invoke-interface {v7, v4, v8}, Lio/reactivex/internal/util/u;->e(Lorg/reactivestreams/v;Ljava/lang/Object;)Z

    .line 61
    move-result p2

    .line 62
    if-eqz p2, :cond_3

    .line 64
    const-wide v2, 0x7fffffffffffffffL

    .line 69
    cmp-long p0, p0, v2

    .line 71
    if-eqz p0, :cond_3

    .line 73
    const-wide/16 p0, 0x1

    .line 75
    invoke-interface {v7, p0, p1}, Lio/reactivex/internal/util/u;->d(J)J

    .line 78
    goto :goto_3

    .line 79
    :cond_5
    invoke-interface {v6}, Lrb/o;->clear()V

    .line 82
    if-eqz p3, :cond_6

    .line 84
    invoke-interface {p3}, Lio/reactivex/disposables/c;->dispose()V

    .line 87
    :cond_6
    new-instance p0, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 89
    const-string p1, "Could not emit value due to lack of requests."

    .line 91
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 94
    invoke-interface {v4, p0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 97
    return-void
.end method

.method static f(Lqb/e;)Z
    .locals 0

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p0}, Lqb/e;->getAsBoolean()Z

    .line 4
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return p0

    .line 6
    :catchall_0
    move-exception p0

    .line 7
    invoke-static {p0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method public static g(Lorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/v<",
            "-TT;>;",
            "Ljava/util/Queue<",
            "TT;>;",
            "Ljava/util/concurrent/atomic/AtomicLong;",
            "Lqb/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p0}, Lorg/reactivestreams/v;->onComplete()V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 14
    move-result-wide v1

    .line 15
    move-object v3, p0

    .line 16
    move-object v4, p1

    .line 17
    move-object v5, p2

    .line 18
    move-object v6, p3

    .line 19
    invoke-static/range {v1 .. v6}, Lio/reactivex/internal/util/v;->h(JLorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)Z

    .line 22
    move-result p0

    .line 23
    move-object v2, v3

    .line 24
    move-object v3, v4

    .line 25
    move-object v4, v5

    .line 26
    move-object v5, v6

    .line 27
    if-eqz p0, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 33
    move-result-wide p0

    .line 34
    const-wide/high16 p2, -0x8000000000000000L

    .line 36
    and-long v0, p0, p2

    .line 38
    const-wide/16 v6, 0x0

    .line 40
    cmp-long v0, v0, v6

    .line 42
    if-eqz v0, :cond_2

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    or-long v0, p0, p2

    .line 47
    invoke-virtual {v4, p0, p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->compareAndSet(JJ)Z

    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_1

    .line 53
    cmp-long p0, p0, v6

    .line 55
    if-eqz p0, :cond_3

    .line 57
    invoke-static/range {v0 .. v5}, Lio/reactivex/internal/util/v;->h(JLorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)Z

    .line 60
    :cond_3
    :goto_0
    return-void
.end method

.method static h(JLorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Lorg/reactivestreams/v<",
            "-TT;>;",
            "Ljava/util/Queue<",
            "TT;>;",
            "Ljava/util/concurrent/atomic/AtomicLong;",
            "Lqb/e;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 3
    and-long v2, p0, v0

    .line 5
    :cond_0
    :goto_0
    cmp-long v4, v2, p0

    .line 7
    const/4 v5, 0x1

    .line 8
    if-eqz v4, :cond_3

    .line 10
    invoke-static {p5}, Lio/reactivex/internal/util/v;->f(Lqb/e;)Z

    .line 13
    move-result v4

    .line 14
    if-eqz v4, :cond_1

    .line 16
    return v5

    .line 17
    :cond_1
    invoke-interface {p3}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 20
    move-result-object v4

    .line 21
    if-nez v4, :cond_2

    .line 23
    invoke-interface {p2}, Lorg/reactivestreams/v;->onComplete()V

    .line 26
    return v5

    .line 27
    :cond_2
    invoke-interface {p2, v4}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 30
    const-wide/16 v4, 0x1

    .line 32
    add-long/2addr v2, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_3
    invoke-static {p5}, Lio/reactivex/internal/util/v;->f(Lqb/e;)Z

    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_4

    .line 40
    return v5

    .line 41
    :cond_4
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_5

    .line 47
    invoke-interface {p2}, Lorg/reactivestreams/v;->onComplete()V

    .line 50
    return v5

    .line 51
    :cond_5
    invoke-virtual {p4}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 54
    move-result-wide p0

    .line 55
    cmp-long v4, p0, v2

    .line 57
    if-nez v4, :cond_0

    .line 59
    const-wide p0, 0x7fffffffffffffffL

    .line 64
    and-long/2addr v2, p0

    .line 65
    neg-long v2, v2

    .line 66
    invoke-virtual {p4, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 69
    move-result-wide v2

    .line 70
    and-long/2addr p0, v2

    .line 71
    const-wide/16 v4, 0x0

    .line 73
    cmp-long p0, p0, v4

    .line 75
    if-nez p0, :cond_6

    .line 77
    const/4 p0, 0x0

    .line 78
    return p0

    .line 79
    :cond_6
    and-long p0, v2, v0

    .line 81
    move-wide v6, v2

    .line 82
    move-wide v2, p0

    .line 83
    move-wide p0, v6

    .line 84
    goto :goto_0
.end method

.method public static i(JLorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Lorg/reactivestreams/v<",
            "-TT;>;",
            "Ljava/util/Queue<",
            "TT;>;",
            "Ljava/util/concurrent/atomic/AtomicLong;",
            "Lqb/e;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    invoke-virtual {p4}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffffffffffffL

    .line 10
    and-long/2addr v2, v0

    .line 11
    const-wide/high16 v4, -0x8000000000000000L

    .line 13
    and-long v6, v0, v4

    .line 15
    invoke-static {v2, v3, p0, p1}, Lio/reactivex/internal/util/d;->c(JJ)J

    .line 18
    move-result-wide v2

    .line 19
    or-long/2addr v2, v6

    .line 20
    invoke-virtual {p4, v0, v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;->compareAndSet(JJ)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    cmp-long v0, v0, v4

    .line 28
    if-nez v0, :cond_1

    .line 30
    or-long/2addr p0, v4

    .line 31
    invoke-static/range {p0 .. p5}, Lio/reactivex/internal/util/v;->h(JLorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)Z

    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public static j(Lorg/reactivestreams/w;I)V
    .locals 2

    .prologue
    .line 1
    if-gez p1, :cond_0

    .line 3
    const-wide v0, 0x7fffffffffffffffL

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    int-to-long v0, p1

    .line 10
    :goto_0
    invoke-interface {p0, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 13
    return-void
.end method
