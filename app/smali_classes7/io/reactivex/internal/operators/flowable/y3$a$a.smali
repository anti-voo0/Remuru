.class final Lio/reactivex/internal/operators/flowable/y3$a$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "FlowableSkipUntil.java"

# interfaces
.implements Lio/reactivex/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/y3$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Lorg/reactivestreams/w;",
        ">;",
        "Lio/reactivex/q<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field private static final b:J = -0x4d9aed7319193fc1L


# instance fields
.field final synthetic a:Lio/reactivex/internal/operators/flowable/y3$a;


# direct methods
.method constructor <init>(Lio/reactivex/internal/operators/flowable/y3$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/y3$a$a;->a:Lio/reactivex/internal/operators/flowable/y3$a;

    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y3$a$a;->a:Lio/reactivex/internal/operators/flowable/y3$a;

    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lio/reactivex/internal/operators/flowable/y3$a;->f:Z

    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y3$a$a;->a:Lio/reactivex/internal/operators/flowable/y3$a;

    .line 3
    iget-object v0, v0, Lio/reactivex/internal/operators/flowable/y3$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y3$a$a;->a:Lio/reactivex/internal/operators/flowable/y3$a;

    .line 10
    iget-object v1, v0, Lio/reactivex/internal/operators/flowable/y3$a;->a:Lorg/reactivestreams/v;

    .line 12
    iget-object v2, v0, Lio/reactivex/internal/operators/flowable/y3$a;->e:Lio/reactivex/internal/util/c;

    .line 14
    invoke-static {v1, p1, v0, v2}, Lio/reactivex/internal/util/l;->d(Lorg/reactivestreams/v;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lio/reactivex/internal/util/c;)V

    .line 17
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/y3$a$a;->a:Lio/reactivex/internal/operators/flowable/y3$a;

    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p1, Lio/reactivex/internal/operators/flowable/y3$a;->f:Z

    .line 6
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lorg/reactivestreams/w;

    .line 12
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 15
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    invoke-static {p0, p1, v0, v1}, Lio/reactivex/internal/subscriptions/j;->i(Ljava/util/concurrent/atomic/AtomicReference;Lorg/reactivestreams/w;J)Z

    .line 9
    return-void
.end method
