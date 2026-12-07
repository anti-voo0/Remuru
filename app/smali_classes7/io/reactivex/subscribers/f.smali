.class public Lio/reactivex/subscribers/f;
.super Lio/reactivex/observers/a;
.source "TestSubscriber.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/subscribers/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/observers/a<",
        "TT;",
        "Lio/reactivex/subscribers/f<",
        "TT;>;>;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# instance fields
.field private final k:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TT;>;"
        }
    .end annotation
.end field

.field private volatile l:Z

.field private final m:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lorg/reactivestreams/w;",
            ">;"
        }
    .end annotation
.end field

.field private final n:Ljava/util/concurrent/atomic/AtomicLong;

.field private o:Lrb/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/l<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/subscribers/f$a;->INSTANCE:Lio/reactivex/subscribers/f$a;

    const-wide v1, 0x7fffffffffffffffL

    invoke-direct {p0, v0, v1, v2}, Lio/reactivex/subscribers/f;-><init>(Lorg/reactivestreams/v;J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    .prologue
    .line 2
    sget-object v0, Lio/reactivex/subscribers/f$a;->INSTANCE:Lio/reactivex/subscribers/f$a;

    invoke-direct {p0, v0, p1, p2}, Lio/reactivex/subscribers/f;-><init>(Lorg/reactivestreams/v;J)V

    return-void
.end method

.method public constructor <init>(Lorg/reactivestreams/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    const-wide v0, 0x7fffffffffffffffL

    .line 3
    invoke-direct {p0, p1, v0, v1}, Lio/reactivex/subscribers/f;-><init>(Lorg/reactivestreams/v;J)V

    return-void
.end method

.method public constructor <init>(Lorg/reactivestreams/v;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;J)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Lio/reactivex/observers/a;-><init>()V

    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    if-ltz v0, :cond_0

    .line 5
    iput-object p1, p0, Lio/reactivex/subscribers/f;->k:Lorg/reactivestreams/v;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, Lio/reactivex/subscribers/f;->n:Ljava/util/concurrent/atomic/AtomicLong;

    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Negative initial request not allowed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static h0()Lio/reactivex/subscribers/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/subscribers/f;

    .line 3
    invoke-direct {v0}, Lio/reactivex/subscribers/f;-><init>()V

    .line 6
    return-object v0
.end method

.method public static i0(J)Lio/reactivex/subscribers/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J)",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/subscribers/f;

    .line 3
    invoke-direct {v0, p0, p1}, Lio/reactivex/subscribers/f;-><init>(J)V

    .line 6
    return-object v0
.end method

.method public static j0(Lorg/reactivestreams/v;)Lio/reactivex/subscribers/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/subscribers/f;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/subscribers/f;-><init>(Lorg/reactivestreams/v;)V

    .line 6
    return-object v0
.end method

.method static k0(I)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_0

    .line 9
    const-string v0, "Unknown("

    .line 11
    const-string v1, ")"

    .line 13
    invoke-static {v0, p0, v1}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const-string p0, "ASYNC"

    .line 20
    return-object p0

    .line 21
    :cond_1
    const-string p0, "SYNC"

    .line 23
    return-object p0

    .line 24
    :cond_2
    const-string p0, "NONE"

    .line 26
    return-object p0
.end method


# virtual methods
.method final b0()Lio/reactivex/subscribers/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/subscribers/f;->o:Lrb/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 8
    const-string v1, "Upstream is not fuseable."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 13
    throw v0
.end method

.method final c0(I)Lio/reactivex/subscribers/f;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lio/reactivex/observers/a;->h:I

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iget-object v1, p0, Lio/reactivex/subscribers/f;->o:Lrb/l;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v1, Ljava/lang/AssertionError;

    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    const-string v3, "Fusion mode different. Expected: "

    .line 15
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-static {p1}, Lio/reactivex/subscribers/f;->k0(I)Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    const-string p1, ", actual: "

    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-static {v0}, Lio/reactivex/subscribers/f;->k0(I)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v1, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 44
    throw v1

    .line 45
    :cond_0
    const-string p1, "Upstream is not fuseable"

    .line 47
    invoke-virtual {p0, p1}, Lio/reactivex/observers/a;->S(Ljava/lang/String;)Ljava/lang/AssertionError;

    .line 50
    move-result-object p1

    .line 51
    throw p1

    .line 52
    :cond_1
    return-object p0
.end method

.method public final cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/subscribers/f;->l:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/subscribers/f;->l:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 13
    :cond_0
    return-void
.end method

.method final d0()Lio/reactivex/subscribers/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/subscribers/f;->o:Lrb/l;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 8
    const-string v1, "Upstream is fuseable."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 13
    throw v0
.end method

.method public final dispose()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/subscribers/f;->cancel()V

    .line 4
    return-void
.end method

.method public final e0()Lio/reactivex/subscribers/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const-string v0, "Not subscribed but errors found"

    .line 20
    invoke-virtual {p0, v0}, Lio/reactivex/observers/a;->S(Ljava/lang/String;)Ljava/lang/AssertionError;

    .line 23
    move-result-object v0

    .line 24
    throw v0

    .line 25
    :cond_1
    const-string v0, "Subscribed!"

    .line 27
    invoke-virtual {p0, v0}, Lio/reactivex/observers/a;->S(Ljava/lang/String;)Ljava/lang/AssertionError;

    .line 30
    move-result-object v0

    .line 31
    throw v0
.end method

.method public final f0(Lqb/g;)Lio/reactivex/subscribers/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Lio/reactivex/subscribers/f<",
            "TT;>;>;)",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p1, p0}, Lqb/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    return-object p0

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 9
    move-result-object p1

    .line 10
    throw p1
.end method

.method public final g0()Lio/reactivex/subscribers/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string v0, "Not subscribed!"

    .line 12
    invoke-virtual {p0, v0}, Lio/reactivex/observers/a;->S(Ljava/lang/String;)Ljava/lang/AssertionError;

    .line 15
    move-result-object v0

    .line 16
    throw v0
.end method

.method public final isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/subscribers/f;->l:Z

    .line 3
    return v0
.end method

.method public final l0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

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

.method public final m0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/subscribers/f;->l:Z

    .line 3
    return v0
.end method

.method protected n0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final o0(J)Lio/reactivex/subscribers/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lio/reactivex/subscribers/f;->request(J)V

    .line 4
    return-object p0
.end method

.method public onComplete()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/observers/a;->f:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/observers/a;->f:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 18
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v2, "onSubscribe not called in proper order"

    .line 22
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    :cond_0
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lio/reactivex/observers/a;->e:Ljava/lang/Thread;

    .line 34
    iget-wide v0, p0, Lio/reactivex/observers/a;->d:J

    .line 36
    const-wide/16 v2, 0x1

    .line 38
    add-long/2addr v0, v2

    .line 39
    iput-wide v0, p0, Lio/reactivex/observers/a;->d:J

    .line 41
    iget-object v0, p0, Lio/reactivex/subscribers/f;->k:Lorg/reactivestreams/v;

    .line 43
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    iget-object v0, p0, Lio/reactivex/observers/a;->a:Ljava/util/concurrent/CountDownLatch;

    .line 48
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    iget-object v1, p0, Lio/reactivex/observers/a;->a:Ljava/util/concurrent/CountDownLatch;

    .line 55
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 58
    throw v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/observers/a;->f:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/observers/a;->f:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 18
    new-instance v1, Ljava/lang/NullPointerException;

    .line 20
    const-string v2, "onSubscribe not called in proper order"

    .line 22
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    :cond_0
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lio/reactivex/observers/a;->e:Ljava/lang/Thread;

    .line 34
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 36
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    if-nez p1, :cond_1

    .line 41
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 43
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 45
    const-string v2, "onError received a null Throwable"

    .line 47
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    :goto_0
    iget-object v0, p0, Lio/reactivex/subscribers/f;->k:Lorg/reactivestreams/v;

    .line 58
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    iget-object p1, p0, Lio/reactivex/observers/a;->a:Ljava/util/concurrent/CountDownLatch;

    .line 63
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 66
    return-void

    .line 67
    :goto_1
    iget-object v0, p0, Lio/reactivex/observers/a;->a:Ljava/util/concurrent/CountDownLatch;

    .line 69
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 72
    throw p1
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/observers/a;->f:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/observers/a;->f:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 18
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v2, "onSubscribe not called in proper order"

    .line 22
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lio/reactivex/observers/a;->e:Ljava/lang/Thread;

    .line 34
    iget v0, p0, Lio/reactivex/observers/a;->h:I

    .line 36
    const/4 v1, 0x2

    .line 37
    if-ne v0, v1, :cond_2

    .line 39
    :goto_0
    :try_start_0
    iget-object p1, p0, Lio/reactivex/subscribers/f;->o:Lrb/l;

    .line 41
    invoke-interface {p1}, Lrb/o;->poll()Ljava/lang/Object;

    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_1

    .line 47
    iget-object v0, p0, Lio/reactivex/observers/a;->b:Ljava/util/List;

    .line 49
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 56
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    iget-object p1, p0, Lio/reactivex/subscribers/f;->o:Lrb/l;

    .line 61
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 64
    :cond_1
    return-void

    .line 65
    :cond_2
    iget-object v0, p0, Lio/reactivex/observers/a;->b:Ljava/util/List;

    .line 67
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    if-nez p1, :cond_3

    .line 72
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 74
    new-instance v1, Ljava/lang/NullPointerException;

    .line 76
    const-string v2, "onNext received a null value"

    .line 78
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 81
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    :cond_3
    iget-object v0, p0, Lio/reactivex/subscribers/f;->k:Lorg/reactivestreams/v;

    .line 86
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 89
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 5

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lio/reactivex/observers/a;->e:Ljava/lang/Thread;

    .line 7
    if-nez p1, :cond_0

    .line 9
    iget-object p1, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 13
    const-string v1, "onSubscribe received a null Subscription"

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {v0, v1, p1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 34
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 36
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lio/reactivex/internal/subscriptions/j;->CANCELLED:Lio/reactivex/internal/subscriptions/j;

    .line 42
    if-eq v0, v1, :cond_4

    .line 44
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 46
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 48
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    const-string v3, "onSubscribe received multiple subscriptions: "

    .line 52
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object p1

    .line 62
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    return-void

    .line 69
    :cond_1
    iget v0, p0, Lio/reactivex/observers/a;->g:I

    .line 71
    if-eqz v0, :cond_3

    .line 73
    instance-of v1, p1, Lrb/l;

    .line 75
    if-eqz v1, :cond_3

    .line 77
    move-object v1, p1

    .line 78
    check-cast v1, Lrb/l;

    .line 80
    iput-object v1, p0, Lio/reactivex/subscribers/f;->o:Lrb/l;

    .line 82
    invoke-interface {v1, v0}, Lrb/k;->e(I)I

    .line 85
    move-result v0

    .line 86
    iput v0, p0, Lio/reactivex/observers/a;->h:I

    .line 88
    const/4 v1, 0x1

    .line 89
    if-ne v0, v1, :cond_3

    .line 91
    iput-boolean v1, p0, Lio/reactivex/observers/a;->f:Z

    .line 93
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, Lio/reactivex/observers/a;->e:Ljava/lang/Thread;

    .line 99
    :goto_0
    :try_start_0
    iget-object p1, p0, Lio/reactivex/subscribers/f;->o:Lrb/l;

    .line 101
    invoke-interface {p1}, Lrb/o;->poll()Ljava/lang/Object;

    .line 104
    move-result-object p1

    .line 105
    if-eqz p1, :cond_2

    .line 107
    iget-object v0, p0, Lio/reactivex/observers/a;->b:Ljava/util/List;

    .line 109
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 112
    goto :goto_0

    .line 113
    :catchall_0
    move-exception p1

    .line 114
    goto :goto_1

    .line 115
    :cond_2
    iget-wide v0, p0, Lio/reactivex/observers/a;->d:J

    .line 117
    const-wide/16 v2, 0x1

    .line 119
    add-long/2addr v0, v2

    .line 120
    iput-wide v0, p0, Lio/reactivex/observers/a;->d:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    return-void

    .line 123
    :goto_1
    iget-object v0, p0, Lio/reactivex/observers/a;->c:Ljava/util/List;

    .line 125
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    goto :goto_2

    .line 129
    :cond_3
    iget-object v0, p0, Lio/reactivex/subscribers/f;->k:Lorg/reactivestreams/v;

    .line 131
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 134
    iget-object v0, p0, Lio/reactivex/subscribers/f;->n:Ljava/util/concurrent/atomic/AtomicLong;

    .line 136
    const-wide/16 v1, 0x0

    .line 138
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndSet(J)J

    .line 141
    move-result-wide v3

    .line 142
    cmp-long v0, v3, v1

    .line 144
    if-eqz v0, :cond_4

    .line 146
    invoke-interface {p1, v3, v4}, Lorg/reactivestreams/w;->request(J)V

    .line 149
    :cond_4
    :goto_2
    return-void
.end method

.method public bridge synthetic p()Lio/reactivex/observers/a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/subscribers/f;->e0()Lio/reactivex/subscribers/f;

    .line 4
    return-object p0
.end method

.method final p0(I)Lio/reactivex/subscribers/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/subscribers/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lio/reactivex/observers/a;->g:I

    .line 3
    return-object p0
.end method

.method public final request(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/subscribers/f;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    iget-object v1, p0, Lio/reactivex/subscribers/f;->n:Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    invoke-static {v0, v1, p1, p2}, Lio/reactivex/internal/subscriptions/j;->b(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicLong;J)V

    .line 8
    return-void
.end method

.method public bridge synthetic s()Lio/reactivex/observers/a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/subscribers/f;->g0()Lio/reactivex/subscribers/f;

    .line 4
    return-object p0
.end method
