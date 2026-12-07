.class final Lio/reactivex/internal/operators/flowable/k3$a;
.super Lio/reactivex/internal/operators/flowable/k3$c;
.source "FlowableSamplePublisher.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/k3;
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
        "Lio/reactivex/internal/operators/flowable/k3$c<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final i:J = -0x2a0bdab9530de829L


# instance fields
.field final g:Ljava/util/concurrent/atomic/AtomicInteger;

.field volatile h:Z


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lorg/reactivestreams/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;",
            "Lorg/reactivestreams/u<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lio/reactivex/internal/operators/flowable/k3$c;-><init>(Lorg/reactivestreams/v;Lorg/reactivestreams/u;)V

    .line 4
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/k3$a;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    return-void
.end method


# virtual methods
.method b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/k3$a;->h:Z

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/k3$a;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/k3$c;->c()V

    .line 15
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/k3$c;->a:Lorg/reactivestreams/v;

    .line 17
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 20
    :cond_0
    return-void
.end method

.method e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/k3$a;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 9
    :cond_0
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/k3$a;->h:Z

    .line 11
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/k3$c;->c()V

    .line 14
    if-eqz v0, :cond_1

    .line 16
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/k3$c;->a:Lorg/reactivestreams/v;

    .line 18
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/k3$a;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 30
    :cond_2
    return-void
.end method
