.class final Lio/reactivex/internal/operators/flowable/p0$b;
.super Lio/reactivex/internal/subscribers/b;
.source "FlowableDistinctUntilChanged.java"

# interfaces
.implements Lrb/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/subscribers/b<",
        "TT;TT;>;",
        "Lrb/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final f:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;TK;>;"
        }
    .end annotation
.end field

.field final g:Lqb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/d<",
            "-TK;-TK;>;"
        }
    .end annotation
.end field

.field h:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TK;"
        }
    .end annotation
.end field

.field i:Z


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;Lqb/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;",
            "Lqb/o<",
            "-TT;TK;>;",
            "Lqb/d<",
            "-TK;-TK;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/subscribers/b;-><init>(Lorg/reactivestreams/v;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/p0$b;->f:Lqb/o;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/p0$b;->g:Lqb/d;

    .line 8
    return-void
.end method


# virtual methods
.method public e(I)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lio/reactivex/internal/subscribers/b;->g(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/p0$b;->tryOnNext(Ljava/lang/Object;)Z

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    iget-object p1, p0, Lio/reactivex/internal/subscribers/b;->b:Lorg/reactivestreams/w;

    .line 9
    const-wide/16 v0, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 14
    :cond_0
    return-void
.end method

.method public poll()Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lpb/g;
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/subscribers/b;->c:Lrb/l;

    .line 3
    invoke-interface {v0}, Lrb/o;->poll()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_1
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p0$b;->f:Lqb/o;

    .line 13
    invoke-interface {v1, v0}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    iget-boolean v2, p0, Lio/reactivex/internal/operators/flowable/p0$b;->i:Z

    .line 19
    const/4 v3, 0x1

    .line 20
    if-nez v2, :cond_2

    .line 22
    iput-boolean v3, p0, Lio/reactivex/internal/operators/flowable/p0$b;->i:Z

    .line 24
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/p0$b;->h:Ljava/lang/Object;

    .line 26
    return-object v0

    .line 27
    :cond_2
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/p0$b;->g:Lqb/d;

    .line 29
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p0$b;->h:Ljava/lang/Object;

    .line 31
    invoke-interface {v2, v4, v1}, Lqb/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_3

    .line 37
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/p0$b;->h:Ljava/lang/Object;

    .line 39
    return-object v0

    .line 40
    :cond_3
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/p0$b;->h:Ljava/lang/Object;

    .line 42
    iget v0, p0, Lio/reactivex/internal/subscribers/b;->e:I

    .line 44
    if-eq v0, v3, :cond_0

    .line 46
    iget-object v0, p0, Lio/reactivex/internal/subscribers/b;->b:Lorg/reactivestreams/w;

    .line 48
    const-wide/16 v1, 0x1

    .line 50
    invoke-interface {v0, v1, v2}, Lorg/reactivestreams/w;->request(J)V

    .line 53
    goto :goto_0
.end method

.method public tryOnNext(Ljava/lang/Object;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/subscribers/b;->d:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, Lio/reactivex/internal/subscribers/b;->e:I

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object v0, p0, Lio/reactivex/internal/subscribers/b;->a:Lorg/reactivestreams/v;

    .line 14
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 17
    return v2

    .line 18
    :cond_1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p0$b;->f:Lqb/o;

    .line 20
    invoke-interface {v0, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    iget-boolean v3, p0, Lio/reactivex/internal/operators/flowable/p0$b;->i:Z

    .line 26
    if-eqz v3, :cond_2

    .line 28
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/p0$b;->g:Lqb/d;

    .line 30
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p0$b;->h:Ljava/lang/Object;

    .line 32
    invoke-interface {v3, v4, v0}, Lqb/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/p0$b;->h:Ljava/lang/Object;

    .line 38
    if-eqz v3, :cond_3

    .line 40
    return v1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    iput-boolean v2, p0, Lio/reactivex/internal/operators/flowable/p0$b;->i:Z

    .line 45
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/p0$b;->h:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    :cond_3
    iget-object v0, p0, Lio/reactivex/internal/subscribers/b;->a:Lorg/reactivestreams/v;

    .line 49
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 52
    return v2

    .line 53
    :goto_0
    invoke-virtual {p0, p1}, Lio/reactivex/internal/subscribers/b;->d(Ljava/lang/Throwable;)V

    .line 56
    return v2
.end method
