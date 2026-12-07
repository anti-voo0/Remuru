.class final Lio/reactivex/internal/operators/flowable/m$b;
.super Ljava/util/concurrent/atomic/AtomicLong;
.source "FlowableBuffer.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;
.implements Lqb/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "C::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;",
        "Lqb/e;"
    }
.end annotation


# static fields
.field private static final l:J = -0x66485ec0ba03436dL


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

.field final c:I

.field final d:I

.field final e:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "TC;>;"
        }
    .end annotation
.end field

.field final f:Ljava/util/concurrent/atomic/AtomicBoolean;

.field g:Lorg/reactivestreams/w;

.field h:Z

.field i:I

.field volatile j:Z

.field k:J


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;IILjava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TC;>;II",
            "Ljava/util/concurrent/Callable<",
            "TC;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m$b;->a:Lorg/reactivestreams/v;

    .line 6
    iput p2, p0, Lio/reactivex/internal/operators/flowable/m$b;->c:I

    .line 8
    iput p3, p0, Lio/reactivex/internal/operators/flowable/m$b;->d:I

    .line 10
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/m$b;->b:Ljava/util/concurrent/Callable;

    .line 12
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 17
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m$b;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 19
    new-instance p1, Ljava/util/ArrayDeque;

    .line 21
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 24
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m$b;->e:Ljava/util/ArrayDeque;

    .line 26
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->j:Z

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->g:Lorg/reactivestreams/w;

    .line 6
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 9
    return-void
.end method

.method public getAsBoolean()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->j:Z

    .line 3
    return v0
.end method

.method public onComplete()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->h:Z

    .line 9
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->k:J

    .line 11
    const-wide/16 v2, 0x0

    .line 13
    cmp-long v2, v0, v2

    .line 15
    if-eqz v2, :cond_1

    .line 17
    invoke-static {p0, v0, v1}, Lio/reactivex/internal/util/d;->e(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 20
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->a:Lorg/reactivestreams/v;

    .line 22
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/m$b;->e:Ljava/util/ArrayDeque;

    .line 24
    invoke-static {v0, v1, p0, p0}, Lio/reactivex/internal/util/v;->g(Lorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)V

    .line 27
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->h:Z

    .line 12
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->e:Ljava/util/ArrayDeque;

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 17
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->a:Lorg/reactivestreams/v;

    .line 19
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 22
    return-void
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
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->e:Ljava/util/ArrayDeque;

    .line 8
    iget v1, p0, Lio/reactivex/internal/operators/flowable/m$b;->i:I

    .line 10
    add-int/lit8 v2, v1, 0x1

    .line 12
    if-nez v1, :cond_1

    .line 14
    :try_start_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/m$b;->b:Ljava/util/concurrent/Callable;

    .line 16
    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    const-string v3, "The bufferSupplier returned a null buffer"

    .line 22
    invoke-static {v1, v3}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    check-cast v1, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 35
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/m$b;->cancel()V

    .line 38
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/m$b;->onError(Ljava/lang/Throwable;)V

    .line 41
    return-void

    .line 42
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Ljava/util/Collection;

    .line 48
    if-eqz v1, :cond_2

    .line 50
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 53
    move-result v3

    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 56
    iget v4, p0, Lio/reactivex/internal/operators/flowable/m$b;->c:I

    .line 58
    if-ne v3, v4, :cond_2

    .line 60
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 63
    invoke-interface {v1, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 66
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/m$b;->k:J

    .line 68
    const-wide/16 v5, 0x1

    .line 70
    add-long/2addr v3, v5

    .line 71
    iput-wide v3, p0, Lio/reactivex/internal/operators/flowable/m$b;->k:J

    .line 73
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/m$b;->a:Lorg/reactivestreams/v;

    .line 75
    invoke-interface {v3, v1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 78
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 81
    move-result-object v0

    .line 82
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_3

    .line 88
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Ljava/util/Collection;

    .line 94
    invoke-interface {v1, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    iget p1, p0, Lio/reactivex/internal/operators/flowable/m$b;->d:I

    .line 100
    if-ne v2, p1, :cond_4

    .line 102
    const/4 v2, 0x0

    .line 103
    :cond_4
    iput v2, p0, Lio/reactivex/internal/operators/flowable/m$b;->i:I

    .line 105
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m$b;->g:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m$b;->g:Lorg/reactivestreams/w;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/m$b;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {p1, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    :cond_0
    return-void
.end method

.method public request(J)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p1, p2}, Lio/reactivex/internal/subscriptions/j;->j(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/m$b;->a:Lorg/reactivestreams/v;

    .line 9
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/m$b;->e:Ljava/util/ArrayDeque;

    .line 11
    move-object v6, p0

    .line 12
    move-object v5, p0

    .line 13
    move-wide v1, p1

    .line 14
    invoke-static/range {v1 .. v6}, Lio/reactivex/internal/util/v;->i(JLorg/reactivestreams/v;Ljava/util/Queue;Ljava/util/concurrent/atomic/AtomicLong;Lqb/e;)Z

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, v5, Lio/reactivex/internal/operators/flowable/m$b;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 23
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 29
    iget-object p1, v5, Lio/reactivex/internal/operators/flowable/m$b;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    const/4 p2, 0x0

    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {p1, p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 39
    iget p1, v5, Lio/reactivex/internal/operators/flowable/m$b;->d:I

    .line 41
    int-to-long p1, p1

    .line 42
    const-wide/16 v3, 0x1

    .line 44
    sub-long v0, v1, v3

    .line 46
    invoke-static {p1, p2, v0, v1}, Lio/reactivex/internal/util/d;->d(JJ)J

    .line 49
    move-result-wide p1

    .line 50
    iget v0, v5, Lio/reactivex/internal/operators/flowable/m$b;->c:I

    .line 52
    int-to-long v0, v0

    .line 53
    invoke-static {v0, v1, p1, p2}, Lio/reactivex/internal/util/d;->c(JJ)J

    .line 56
    move-result-wide p1

    .line 57
    iget-object v0, v5, Lio/reactivex/internal/operators/flowable/m$b;->g:Lorg/reactivestreams/w;

    .line 59
    invoke-interface {v0, p1, p2}, Lorg/reactivestreams/w;->request(J)V

    .line 62
    return-void

    .line 63
    :cond_1
    iget p1, v5, Lio/reactivex/internal/operators/flowable/m$b;->d:I

    .line 65
    int-to-long p1, p1

    .line 66
    invoke-static {p1, p2, v1, v2}, Lio/reactivex/internal/util/d;->d(JJ)J

    .line 69
    move-result-wide p1

    .line 70
    iget-object v0, v5, Lio/reactivex/internal/operators/flowable/m$b;->g:Lorg/reactivestreams/w;

    .line 72
    invoke-interface {v0, p1, p2}, Lorg/reactivestreams/w;->request(J)V

    .line 75
    return-void

    .line 76
    :cond_2
    move-object v5, p0

    .line 77
    :goto_0
    return-void
.end method
