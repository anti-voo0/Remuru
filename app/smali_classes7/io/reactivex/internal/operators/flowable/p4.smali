.class public final Lio/reactivex/internal/operators/flowable/p4;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableTimeoutTimed.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/p4$d;,
        Lio/reactivex/internal/operators/flowable/p4$a;,
        Lio/reactivex/internal/operators/flowable/p4$b;,
        Lio/reactivex/internal/operators/flowable/p4$e;,
        Lio/reactivex/internal/operators/flowable/p4$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field final b:J

.field final c:Ljava/util/concurrent/TimeUnit;

.field final d:Lio/reactivex/j0;

.field final e:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/l;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Lorg/reactivestreams/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Lorg/reactivestreams/u<",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/p4;->b:J

    .line 6
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/p4;->c:Ljava/util/concurrent/TimeUnit;

    .line 8
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/p4;->d:Lio/reactivex/j0;

    .line 10
    iput-object p6, p0, Lio/reactivex/internal/operators/flowable/p4;->e:Lorg/reactivestreams/u;

    .line 12
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p4;->e:Lorg/reactivestreams/u;

    .line 3
    const-wide/16 v7, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Lio/reactivex/internal/operators/flowable/p4$c;

    .line 9
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/p4;->b:J

    .line 11
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p4;->c:Ljava/util/concurrent/TimeUnit;

    .line 13
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p4;->d:Lio/reactivex/j0;

    .line 15
    invoke-virtual {v1}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 18
    move-result-object v5

    .line 19
    move-object v1, p1

    .line 20
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/flowable/p4$c;-><init>(Lorg/reactivestreams/v;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0$c;)V

    .line 23
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 26
    invoke-virtual {v0, v7, v8}, Lio/reactivex/internal/operators/flowable/p4$c;->c(J)V

    .line 29
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 31
    invoke-virtual {v1, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 34
    return-void

    .line 35
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/flowable/p4$b;

    .line 37
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/p4;->b:J

    .line 39
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p4;->c:Ljava/util/concurrent/TimeUnit;

    .line 41
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p4;->d:Lio/reactivex/j0;

    .line 43
    invoke-virtual {v5}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 46
    move-result-object v5

    .line 47
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/p4;->e:Lorg/reactivestreams/u;

    .line 49
    move-object v1, p1

    .line 50
    invoke-direct/range {v0 .. v6}, Lio/reactivex/internal/operators/flowable/p4$b;-><init>(Lorg/reactivestreams/v;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0$c;Lorg/reactivestreams/u;)V

    .line 53
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 56
    invoke-virtual {v0, v7, v8}, Lio/reactivex/internal/operators/flowable/p4$b;->i(J)V

    .line 59
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 61
    invoke-virtual {v1, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 64
    return-void
.end method
