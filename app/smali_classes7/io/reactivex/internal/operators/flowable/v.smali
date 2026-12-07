.class public final Lio/reactivex/internal/operators/flowable/v;
.super Lio/reactivex/l;
.source "FlowableCombineLatest.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/v$c;,
        Lio/reactivex/internal/operators/flowable/v$b;,
        Lio/reactivex/internal/operators/flowable/v$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/l<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final a:[Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lorg/reactivestreams/u<",
            "+TT;>;"
        }
    .end annotation

    .annotation build Lpb/g;
    .end annotation
.end field

.field final b:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/u<",
            "+TT;>;>;"
        }
    .end annotation

    .annotation build Lpb/g;
    .end annotation
.end field

.field final c:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;"
        }
    .end annotation
.end field

.field final d:I

.field final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/Iterable;Lqb/o;IZ)V
    .locals 1
    .param p1    # Ljava/lang/Iterable;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .param p2    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/u<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 7
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/v;->a:[Lorg/reactivestreams/u;

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v;->b:Ljava/lang/Iterable;

    .line 10
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/v;->c:Lqb/o;

    .line 11
    iput p3, p0, Lio/reactivex/internal/operators/flowable/v;->d:I

    .line 12
    iput-boolean p4, p0, Lio/reactivex/internal/operators/flowable/v;->e:Z

    return-void
.end method

.method public constructor <init>([Lorg/reactivestreams/u;Lqb/o;IZ)V
    .locals 0
    .param p1    # [Lorg/reactivestreams/u;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .param p2    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/u<",
            "+TT;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 2
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v;->a:[Lorg/reactivestreams/u;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v;->b:Ljava/lang/Iterable;

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/v;->c:Lqb/o;

    .line 5
    iput p3, p0, Lio/reactivex/internal/operators/flowable/v;->d:I

    .line 6
    iput-boolean p4, p0, Lio/reactivex/internal/operators/flowable/v;->e:Z

    return-void
.end method


# virtual methods
.method public subscribeActual(Lorg/reactivestreams/v;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v;->a:[Lorg/reactivestreams/u;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_2

    .line 6
    const/16 v0, 0x8

    .line 8
    new-array v0, v0, [Lorg/reactivestreams/u;

    .line 10
    :try_start_0
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/v;->b:Ljava/lang/Iterable;

    .line 12
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object v2

    .line 16
    const-string v3, "The iterator returned is null"

    .line 18
    invoke-static {v2, v3}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    check-cast v2, Ljava/util/Iterator;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 23
    move v3, v1

    .line 24
    :goto_0
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    if-nez v4, :cond_0

    .line 30
    :goto_1
    move v5, v3

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    :try_start_2
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    move-result-object v4

    .line 36
    const-string v5, "The publisher returned by the iterator is null"

    .line 38
    invoke-static {v4, v5}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    check-cast v4, Lorg/reactivestreams/u;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    array-length v5, v0

    .line 44
    if-ne v3, v5, :cond_1

    .line 46
    shr-int/lit8 v5, v3, 0x2

    .line 48
    add-int/2addr v5, v3

    .line 49
    new-array v5, v5, [Lorg/reactivestreams/u;

    .line 51
    invoke-static {v0, v1, v5, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 54
    move-object v0, v5

    .line 55
    :cond_1
    add-int/lit8 v5, v3, 0x1

    .line 57
    aput-object v4, v0, v3

    .line 59
    move v3, v5

    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 65
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/v;)V

    .line 68
    return-void

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 73
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/v;)V

    .line 76
    return-void

    .line 77
    :catchall_2
    move-exception v0

    .line 78
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 81
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/v;)V

    .line 84
    return-void

    .line 85
    :cond_2
    array-length v3, v0

    .line 86
    goto :goto_1

    .line 87
    :goto_2
    if-nez v5, :cond_3

    .line 89
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/g;->a(Lorg/reactivestreams/v;)V

    .line 92
    return-void

    .line 93
    :cond_3
    const/4 v2, 0x1

    .line 94
    if-ne v5, v2, :cond_4

    .line 96
    aget-object v0, v0, v1

    .line 98
    new-instance v1, Lio/reactivex/internal/operators/flowable/c2$b;

    .line 100
    new-instance v2, Lio/reactivex/internal/operators/flowable/v$c;

    .line 102
    invoke-direct {v2, p0}, Lio/reactivex/internal/operators/flowable/v$c;-><init>(Lio/reactivex/internal/operators/flowable/v;)V

    .line 105
    invoke-direct {v1, p1, v2}, Lio/reactivex/internal/operators/flowable/c2$b;-><init>(Lorg/reactivestreams/v;Lqb/o;)V

    .line 108
    invoke-interface {v0, v1}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 111
    return-void

    .line 112
    :cond_4
    new-instance v2, Lio/reactivex/internal/operators/flowable/v$a;

    .line 114
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/v;->c:Lqb/o;

    .line 116
    iget v6, p0, Lio/reactivex/internal/operators/flowable/v;->d:I

    .line 118
    iget-boolean v7, p0, Lio/reactivex/internal/operators/flowable/v;->e:Z

    .line 120
    move-object v3, p1

    .line 121
    invoke-direct/range {v2 .. v7}, Lio/reactivex/internal/operators/flowable/v$a;-><init>(Lorg/reactivestreams/v;Lqb/o;IIZ)V

    .line 124
    invoke-interface {v3, v2}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 127
    invoke-virtual {v2, v0, v5}, Lio/reactivex/internal/operators/flowable/v$a;->o([Lorg/reactivestreams/u;I)V

    .line 130
    return-void
.end method
