.class public final Lio/reactivex/processors/h;
.super Lio/reactivex/processors/c;
.source "UnicastProcessor.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/processors/h$a;
    }
.end annotation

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
.field final a:Lio/reactivex/internal/queue/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/queue/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field final c:Z

.field volatile d:Z

.field e:Ljava/lang/Throwable;

.field final f:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lorg/reactivestreams/v<",
            "-TT;>;>;"
        }
    .end annotation
.end field

.field volatile g:Z

.field final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final i:Lio/reactivex/internal/subscriptions/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/subscriptions/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field final j:Ljava/util/concurrent/atomic/AtomicLong;

.field k:Z


# direct methods
.method constructor <init>(I)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 9
    invoke-direct {p0, p1, v0, v1}, Lio/reactivex/processors/h;-><init>(ILjava/lang/Runnable;Z)V

    return-void
.end method

.method constructor <init>(ILjava/lang/Runnable;)V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 10
    invoke-direct {p0, p1, p2, v0}, Lio/reactivex/processors/h;-><init>(ILjava/lang/Runnable;Z)V

    return-void
.end method

.method constructor <init>(ILjava/lang/Runnable;Z)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 2
    new-instance v0, Lio/reactivex/internal/queue/c;

    const-string v1, "capacityHint"

    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    invoke-direct {v0, p1}, Lio/reactivex/internal/queue/c;-><init>(I)V

    iput-object v0, p0, Lio/reactivex/processors/h;->a:Lio/reactivex/internal/queue/c;

    .line 3
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lio/reactivex/processors/h;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    iput-boolean p3, p0, Lio/reactivex/processors/h;->c:Z

    .line 5
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, Lio/reactivex/processors/h;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    new-instance p1, Lio/reactivex/processors/h$a;

    invoke-direct {p1, p0}, Lio/reactivex/processors/h$a;-><init>(Lio/reactivex/processors/h;)V

    iput-object p1, p0, Lio/reactivex/processors/h;->i:Lio/reactivex/internal/subscriptions/c;

    .line 8
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object p1, p0, Lio/reactivex/processors/h;->j:Ljava/util/concurrent/atomic/AtomicLong;

    return-void
.end method

.method public static j()Lio/reactivex/processors/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lio/reactivex/processors/h<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/h;

    .line 3
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lio/reactivex/processors/h;-><init>(I)V

    .line 10
    return-object v0
.end method

.method public static k(I)Lio/reactivex/processors/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lio/reactivex/processors/h<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/h;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/processors/h;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static l(ILjava/lang/Runnable;)Lio/reactivex/processors/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Ljava/lang/Runnable;",
            ")",
            "Lio/reactivex/processors/h<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    const-string v0, "onTerminate"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/processors/h;

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/processors/h;-><init>(ILjava/lang/Runnable;Z)V

    .line 12
    return-object v0
.end method

.method public static m(ILjava/lang/Runnable;Z)Lio/reactivex/processors/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Ljava/lang/Runnable;",
            "Z)",
            "Lio/reactivex/processors/h<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    const-string v0, "onTerminate"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/processors/h;

    .line 8
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/processors/h;-><init>(ILjava/lang/Runnable;Z)V

    .line 11
    return-object v0
.end method

.method public static n(Z)Lio/reactivex/processors/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(Z)",
            "Lio/reactivex/processors/h<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/h;

    .line 3
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2, p0}, Lio/reactivex/processors/h;-><init>(ILjava/lang/Runnable;Z)V

    .line 11
    return-object v0
.end method


# virtual methods
.method public d()Ljava/lang/Throwable;
    .locals 1
    .annotation build Lpb/g;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method i(ZZZLorg/reactivestreams/v;Lio/reactivex/internal/queue/c;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZZ",
            "Lorg/reactivestreams/v<",
            "-TT;>;",
            "Lio/reactivex/internal/queue/c<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/h;->g:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p5}, Lio/reactivex/internal/queue/c;->clear()V

    .line 10
    iget-object p1, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 15
    return v1

    .line 16
    :cond_0
    if-eqz p2, :cond_3

    .line 18
    if-eqz p1, :cond_1

    .line 20
    iget-object p1, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 22
    if-eqz p1, :cond_1

    .line 24
    invoke-virtual {p5}, Lio/reactivex/internal/queue/c;->clear()V

    .line 27
    iget-object p1, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 32
    iget-object p1, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 34
    invoke-interface {p4, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 37
    return v1

    .line 38
    :cond_1
    if-eqz p3, :cond_3

    .line 40
    iget-object p1, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 42
    iget-object p2, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    invoke-virtual {p2, v2}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 47
    if-eqz p1, :cond_2

    .line 49
    invoke-interface {p4, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-interface {p4}, Lorg/reactivestreams/v;->onComplete()V

    .line 56
    :goto_0
    return v1

    .line 57
    :cond_3
    const/4 p1, 0x0

    .line 58
    return p1
.end method

.method o()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/h;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ljava/lang/Runnable;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 15
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-boolean v0, p0, Lio/reactivex/processors/h;->g:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 13
    invoke-virtual {p0}, Lio/reactivex/processors/h;->o()V

    .line 16
    invoke-virtual {p0}, Lio/reactivex/processors/h;->p()V

    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "onError called with null. Null values are generally not allowed in 2.x operators and sources."

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 8
    if-nez v0, :cond_1

    .line 10
    iget-boolean v0, p0, Lio/reactivex/processors/h;->g:Z

    .line 12
    if-eqz v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput-object p1, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lio/reactivex/processors/h;->d:Z

    .line 20
    invoke-virtual {p0}, Lio/reactivex/processors/h;->o()V

    .line 23
    invoke-virtual {p0}, Lio/reactivex/processors/h;->p()V

    .line 26
    return-void

    .line 27
    :cond_1
    :goto_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 30
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources."

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 8
    if-nez v0, :cond_1

    .line 10
    iget-boolean v0, p0, Lio/reactivex/processors/h;->g:Z

    .line 12
    if-eqz v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lio/reactivex/processors/h;->a:Lio/reactivex/internal/queue/c;

    .line 17
    invoke-virtual {v0, p1}, Lio/reactivex/internal/queue/c;->offer(Ljava/lang/Object;)Z

    .line 20
    invoke-virtual {p0}, Lio/reactivex/processors/h;->p()V

    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/h;->d:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-boolean v0, p0, Lio/reactivex/processors/h;->g:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide v0, 0x7fffffffffffffffL

    .line 15
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 18
    return-void

    .line 19
    :cond_1
    :goto_0
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 22
    return-void
.end method

.method p()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/h;->i:Lio/reactivex/internal/subscriptions/c;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lorg/reactivestreams/v;

    .line 18
    const/4 v1, 0x1

    .line 19
    :goto_0
    if-eqz v0, :cond_2

    .line 21
    iget-boolean v1, p0, Lio/reactivex/processors/h;->k:Z

    .line 23
    if-eqz v1, :cond_1

    .line 25
    invoke-virtual {p0, v0}, Lio/reactivex/processors/h;->q(Lorg/reactivestreams/v;)V

    .line 28
    return-void

    .line 29
    :cond_1
    invoke-virtual {p0, v0}, Lio/reactivex/processors/h;->r(Lorg/reactivestreams/v;)V

    .line 32
    return-void

    .line 33
    :cond_2
    iget-object v0, p0, Lio/reactivex/processors/h;->i:Lio/reactivex/internal/subscriptions/c;

    .line 35
    neg-int v1, v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_3

    .line 42
    :goto_1
    return-void

    .line 43
    :cond_3
    iget-object v0, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lorg/reactivestreams/v;

    .line 51
    goto :goto_0
.end method

.method q(Lorg/reactivestreams/v;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/h;->a:Lio/reactivex/internal/queue/c;

    .line 3
    iget-boolean v1, p0, Lio/reactivex/processors/h;->c:Z

    .line 5
    const/4 v2, 0x1

    .line 6
    :cond_0
    iget-boolean v3, p0, Lio/reactivex/processors/h;->g:Z

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v3, :cond_1

    .line 11
    iget-object p1, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 16
    return-void

    .line 17
    :cond_1
    iget-boolean v3, p0, Lio/reactivex/processors/h;->d:Z

    .line 19
    if-nez v1, :cond_2

    .line 21
    if-eqz v3, :cond_2

    .line 23
    iget-object v5, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 25
    if-eqz v5, :cond_2

    .line 27
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 30
    iget-object v0, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 32
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 35
    iget-object v0, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 37
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 40
    return-void

    .line 41
    :cond_2
    invoke-interface {p1, v4}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 44
    if-eqz v3, :cond_4

    .line 46
    iget-object v0, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 51
    iget-object v0, p0, Lio/reactivex/processors/h;->e:Ljava/lang/Throwable;

    .line 53
    if-eqz v0, :cond_3

    .line 55
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 58
    return-void

    .line 59
    :cond_3
    invoke-interface {p1}, Lorg/reactivestreams/v;->onComplete()V

    .line 62
    return-void

    .line 63
    :cond_4
    iget-object v3, p0, Lio/reactivex/processors/h;->i:Lio/reactivex/internal/subscriptions/c;

    .line 65
    neg-int v2, v2

    .line 66
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_0

    .line 72
    return-void
.end method

.method r(Lorg/reactivestreams/v;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v5, v0, Lio/reactivex/processors/h;->a:Lio/reactivex/internal/queue/c;

    .line 5
    iget-boolean v1, v0, Lio/reactivex/processors/h;->c:Z

    .line 7
    const/4 v6, 0x1

    .line 8
    xor-int/2addr v1, v6

    .line 9
    move v7, v6

    .line 10
    :cond_0
    iget-object v2, v0, Lio/reactivex/processors/h;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 12
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 15
    move-result-wide v8

    .line 16
    const-wide/16 v10, 0x0

    .line 18
    move-wide v12, v10

    .line 19
    :goto_0
    cmp-long v14, v8, v12

    .line 21
    if-eqz v14, :cond_3

    .line 23
    iget-boolean v2, v0, Lio/reactivex/processors/h;->d:Z

    .line 25
    invoke-virtual {v5}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 28
    move-result-object v15

    .line 29
    if-nez v15, :cond_1

    .line 31
    move v3, v6

    .line 32
    :goto_1
    move-object/from16 v4, p1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    const/4 v3, 0x0

    .line 36
    goto :goto_1

    .line 37
    :goto_2
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/processors/h;->i(ZZZLorg/reactivestreams/v;Lio/reactivex/internal/queue/c;)Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 43
    goto :goto_4

    .line 44
    :cond_2
    if-eqz v3, :cond_4

    .line 46
    :cond_3
    move-object/from16 v4, p1

    .line 48
    goto :goto_3

    .line 49
    :cond_4
    move-object/from16 v4, p1

    .line 51
    invoke-interface {v4, v15}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 54
    const-wide/16 v2, 0x1

    .line 56
    add-long/2addr v12, v2

    .line 57
    goto :goto_0

    .line 58
    :goto_3
    if-nez v14, :cond_5

    .line 60
    iget-boolean v2, v0, Lio/reactivex/processors/h;->d:Z

    .line 62
    invoke-virtual {v5}, Lio/reactivex/internal/queue/c;->isEmpty()Z

    .line 65
    move-result v3

    .line 66
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/processors/h;->i(ZZZLorg/reactivestreams/v;Lio/reactivex/internal/queue/c;)Z

    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_5

    .line 72
    goto :goto_4

    .line 73
    :cond_5
    cmp-long v2, v12, v10

    .line 75
    if-eqz v2, :cond_6

    .line 77
    const-wide v2, 0x7fffffffffffffffL

    .line 82
    cmp-long v2, v8, v2

    .line 84
    if-eqz v2, :cond_6

    .line 86
    iget-object v2, v0, Lio/reactivex/processors/h;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 88
    neg-long v3, v12

    .line 89
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 92
    :cond_6
    iget-object v2, v0, Lio/reactivex/processors/h;->i:Lio/reactivex/internal/subscriptions/c;

    .line 94
    neg-int v3, v7

    .line 95
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 98
    move-result v7

    .line 99
    if-nez v7, :cond_0

    .line 101
    :goto_4
    return-void
.end method

.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/h;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lio/reactivex/processors/h;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iget-object v0, p0, Lio/reactivex/processors/h;->i:Lio/reactivex/internal/subscriptions/c;

    .line 21
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 24
    iget-object v0, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 29
    iget-boolean p1, p0, Lio/reactivex/processors/h;->g:Z

    .line 31
    if-eqz p1, :cond_0

    .line 33
    iget-object p1, p0, Lio/reactivex/processors/h;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 39
    return-void

    .line 40
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/processors/h;->p()V

    .line 43
    return-void

    .line 44
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    const-string v1, "This processor allows only a single Subscriber"

    .line 48
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/v;)V

    .line 54
    return-void
.end method
