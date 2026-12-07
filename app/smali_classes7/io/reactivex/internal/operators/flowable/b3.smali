.class public final Lio/reactivex/internal/operators/flowable/b3;
.super Lio/reactivex/k0;
.source "FlowableReduceWithSingle.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final a:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TR;>;"
        }
    .end annotation
.end field

.field final c:Lqb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/c<",
            "TR;-TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/reactivestreams/u;Ljava/util/concurrent/Callable;Lqb/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/u<",
            "TT;>;",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lqb/c<",
            "TR;-TT;TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/b3;->a:Lorg/reactivestreams/u;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/b3;->b:Ljava/util/concurrent/Callable;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/b3;->c:Lqb/c;

    .line 10
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/b3;->b:Ljava/util/concurrent/Callable;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The seedSupplier returned a null value"

    .line 9
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/b3;->a:Lorg/reactivestreams/u;

    .line 14
    new-instance v2, Lio/reactivex/internal/operators/flowable/a3$a;

    .line 16
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/b3;->c:Lqb/c;

    .line 18
    invoke-direct {v2, p1, v3, v0}, Lio/reactivex/internal/operators/flowable/a3$a;-><init>(Lio/reactivex/n0;Lqb/c;Ljava/lang/Object;)V

    .line 21
    invoke-interface {v1, v2}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 29
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 32
    return-void
.end method
