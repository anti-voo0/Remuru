.class public final Lio/reactivex/internal/operators/flowable/v2;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowablePublishMulticast.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/v2$b;,
        Lio/reactivex/internal/operators/flowable/v2$a;,
        Lio/reactivex/internal/operators/flowable/v2$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:Z


# direct methods
.method public constructor <init>(Lio/reactivex/l;Lqb/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;",
            "Lqb/o<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/v2;->b:Lqb/o;

    .line 6
    iput p3, p0, Lio/reactivex/internal/operators/flowable/v2;->c:I

    .line 8
    iput-boolean p4, p0, Lio/reactivex/internal/operators/flowable/v2;->d:Z

    .line 10
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/v2$a;

    .line 3
    iget v1, p0, Lio/reactivex/internal/operators/flowable/v2;->c:I

    .line 5
    iget-boolean v2, p0, Lio/reactivex/internal/operators/flowable/v2;->d:Z

    .line 7
    invoke-direct {v0, v1, v2}, Lio/reactivex/internal/operators/flowable/v2$a;-><init>(IZ)V

    .line 10
    :try_start_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/v2;->b:Lqb/o;

    .line 12
    invoke-interface {v1, v0}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "selector returned a null Publisher"

    .line 18
    invoke-static {v1, v2}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    check-cast v1, Lorg/reactivestreams/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    new-instance v2, Lio/reactivex/internal/operators/flowable/v2$c;

    .line 25
    invoke-direct {v2, p1, v0}, Lio/reactivex/internal/operators/flowable/v2$c;-><init>(Lorg/reactivestreams/v;Lio/reactivex/internal/operators/flowable/v2$a;)V

    .line 28
    invoke-interface {v1, v2}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 31
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 33
    invoke-virtual {p1, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 41
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/v;)V

    .line 44
    return-void
.end method
