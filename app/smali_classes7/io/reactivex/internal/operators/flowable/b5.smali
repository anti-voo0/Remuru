.class public final Lio/reactivex/internal/operators/flowable/b5;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableWithLatestFromMany.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/b5$a;,
        Lio/reactivex/internal/operators/flowable/b5$c;,
        Lio/reactivex/internal/operators/flowable/b5$b;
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
.field final b:[Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lorg/reactivestreams/u<",
            "*>;"
        }
    .end annotation

    .annotation build Lpb/g;
    .end annotation
.end field

.field final c:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/u<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lpb/g;
    .end annotation
.end field

.field final d:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/l;Ljava/lang/Iterable;Lqb/o;)V
    .locals 0
    .param p1    # Lio/reactivex/l;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Iterable;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .param p3    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/u<",
            "*>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)V"
        }
    .end annotation

    .prologue
    .line 5
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/b5;->b:[Lorg/reactivestreams/u;

    .line 7
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/b5;->c:Ljava/lang/Iterable;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/b5;->d:Lqb/o;

    return-void
.end method

.method public constructor <init>(Lio/reactivex/l;[Lorg/reactivestreams/u;Lqb/o;)V
    .locals 0
    .param p1    # Lio/reactivex/l;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .param p2    # [Lorg/reactivestreams/u;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;[",
            "Lorg/reactivestreams/u<",
            "*>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 2
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/b5;->b:[Lorg/reactivestreams/u;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/b5;->c:Ljava/lang/Iterable;

    .line 4
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/b5;->d:Lqb/o;

    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/b5;->b:[Lorg/reactivestreams/u;

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/16 v0, 0x8

    .line 7
    new-array v0, v0, [Lorg/reactivestreams/u;

    .line 9
    :try_start_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/b5;->c:Ljava/lang/Iterable;

    .line 11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_2

    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lorg/reactivestreams/u;

    .line 28
    array-length v4, v0

    .line 29
    if-ne v2, v4, :cond_0

    .line 31
    shr-int/lit8 v4, v2, 0x1

    .line 33
    add-int/2addr v4, v2

    .line 34
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    check-cast v0, [Lorg/reactivestreams/u;

    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_2

    .line 43
    :cond_0
    :goto_1
    add-int/lit8 v4, v2, 0x1

    .line 45
    aput-object v3, v0, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    move v2, v4

    .line 48
    goto :goto_0

    .line 49
    :goto_2
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 52
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/v;)V

    .line 55
    return-void

    .line 56
    :cond_1
    array-length v2, v0

    .line 57
    :cond_2
    if-nez v2, :cond_3

    .line 59
    new-instance v0, Lio/reactivex/internal/operators/flowable/c2;

    .line 61
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 63
    new-instance v2, Lio/reactivex/internal/operators/flowable/b5$a;

    .line 65
    invoke-direct {v2, p0}, Lio/reactivex/internal/operators/flowable/b5$a;-><init>(Lio/reactivex/internal/operators/flowable/b5;)V

    .line 68
    invoke-direct {v0, v1, v2}, Lio/reactivex/internal/operators/flowable/c2;-><init>(Lio/reactivex/l;Lqb/o;)V

    .line 71
    invoke-virtual {v0, p1}, Lio/reactivex/internal/operators/flowable/c2;->subscribeActual(Lorg/reactivestreams/v;)V

    .line 74
    return-void

    .line 75
    :cond_3
    new-instance v1, Lio/reactivex/internal/operators/flowable/b5$b;

    .line 77
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/b5;->d:Lqb/o;

    .line 79
    invoke-direct {v1, p1, v3, v2}, Lio/reactivex/internal/operators/flowable/b5$b;-><init>(Lorg/reactivestreams/v;Lqb/o;I)V

    .line 82
    invoke-interface {p1, v1}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 85
    invoke-virtual {v1, v0, v2}, Lio/reactivex/internal/operators/flowable/b5$b;->e([Lorg/reactivestreams/u;I)V

    .line 88
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 90
    invoke-virtual {p1, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 93
    return-void
.end method
