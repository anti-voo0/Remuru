.class final Lio/reactivex/internal/operators/flowable/v4$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableWindow.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/v4;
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
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final h:J = -0x20d478356927aeadL


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final b:J

.field final c:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final d:I

.field e:J

.field f:Lorg/reactivestreams/w;

.field g:Lio/reactivex/processors/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/processors/h<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;JI)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;>;JI)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 5
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v4$a;->a:Lorg/reactivestreams/v;

    .line 7
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/v4$a;->b:J

    .line 9
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 14
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v4$a;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    iput p4, p0, Lio/reactivex/internal/operators/flowable/v4$a;->d:I

    .line 18
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/v4$a;->run()V

    .line 14
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->g:Lio/reactivex/processors/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/v4$a;->g:Lio/reactivex/processors/h;

    .line 8
    invoke-virtual {v0}, Lio/reactivex/processors/h;->onComplete()V

    .line 11
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 16
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->g:Lio/reactivex/processors/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/v4$a;->g:Lio/reactivex/processors/h;

    .line 8
    invoke-virtual {v0, p1}, Lio/reactivex/processors/h;->onError(Ljava/lang/Throwable;)V

    .line 11
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 16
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
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->e:J

    .line 3
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/v4$a;->g:Lio/reactivex/processors/h;

    .line 5
    const-wide/16 v3, 0x0

    .line 7
    cmp-long v5, v0, v3

    .line 9
    if-nez v5, :cond_0

    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 14
    iget v2, p0, Lio/reactivex/internal/operators/flowable/v4$a;->d:I

    .line 16
    invoke-static {v2, p0}, Lio/reactivex/processors/h;->l(ILjava/lang/Runnable;)Lio/reactivex/processors/h;

    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, Lio/reactivex/internal/operators/flowable/v4$a;->g:Lio/reactivex/processors/h;

    .line 22
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/v4$a;->a:Lorg/reactivestreams/v;

    .line 24
    invoke-interface {v5, v2}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 27
    :cond_0
    const-wide/16 v5, 0x1

    .line 29
    add-long/2addr v0, v5

    .line 30
    invoke-virtual {v2, p1}, Lio/reactivex/processors/h;->onNext(Ljava/lang/Object;)V

    .line 33
    iget-wide v5, p0, Lio/reactivex/internal/operators/flowable/v4$a;->b:J

    .line 35
    cmp-long p1, v0, v5

    .line 37
    if-nez p1, :cond_1

    .line 39
    iput-wide v3, p0, Lio/reactivex/internal/operators/flowable/v4$a;->e:J

    .line 41
    const/4 p1, 0x0

    .line 42
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v4$a;->g:Lio/reactivex/processors/h;

    .line 44
    invoke-virtual {v2}, Lio/reactivex/processors/h;->onComplete()V

    .line 47
    return-void

    .line 48
    :cond_1
    iput-wide v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->e:J

    .line 50
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->f:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v4$a;->f:Lorg/reactivestreams/w;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/v4$a;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {p1, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    :cond_0
    return-void
.end method

.method public request(J)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p1, p2}, Lio/reactivex/internal/subscriptions/j;->j(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->b:J

    .line 9
    invoke-static {v0, v1, p1, p2}, Lio/reactivex/internal/util/d;->d(JJ)J

    .line 12
    move-result-wide p1

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->f:Lorg/reactivestreams/w;

    .line 15
    invoke-interface {v0, p1, p2}, Lorg/reactivestreams/w;->request(J)V

    .line 18
    :cond_0
    return-void
.end method

.method public run()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v4$a;->f:Lorg/reactivestreams/w;

    .line 9
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 12
    :cond_0
    return-void
.end method
