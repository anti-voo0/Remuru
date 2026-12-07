.class public final Lio/reactivex/internal/operators/flowable/r;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableBufferTimed.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/r$a;,
        Lio/reactivex/internal/operators/flowable/r$c;,
        Lio/reactivex/internal/operators/flowable/r$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;TU;>;"
    }
.end annotation


# instance fields
.field final b:J

.field final c:J

.field final d:Ljava/util/concurrent/TimeUnit;

.field final e:Lio/reactivex/j0;

.field final f:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field

.field final g:I

.field final h:Z


# direct methods
.method public constructor <init>(Lio/reactivex/l;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Ljava/util/concurrent/Callable;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/r;->b:J

    .line 6
    iput-wide p4, p0, Lio/reactivex/internal/operators/flowable/r;->c:J

    .line 8
    iput-object p6, p0, Lio/reactivex/internal/operators/flowable/r;->d:Ljava/util/concurrent/TimeUnit;

    .line 10
    iput-object p7, p0, Lio/reactivex/internal/operators/flowable/r;->e:Lio/reactivex/j0;

    .line 12
    iput-object p8, p0, Lio/reactivex/internal/operators/flowable/r;->f:Ljava/util/concurrent/Callable;

    .line 14
    iput p9, p0, Lio/reactivex/internal/operators/flowable/r;->g:I

    .line 16
    iput-boolean p10, p0, Lio/reactivex/internal/operators/flowable/r;->h:Z

    .line 18
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/r;->b:J

    .line 3
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/r;->c:J

    .line 5
    cmp-long v0, v3, v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    iget v0, p0, Lio/reactivex/internal/operators/flowable/r;->g:I

    .line 12
    const v2, 0x7fffffff

    .line 15
    if-ne v0, v2, :cond_0

    .line 17
    iget-object v7, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 19
    new-instance v0, Lio/reactivex/internal/operators/flowable/r$b;

    .line 21
    move v2, v1

    .line 22
    new-instance v1, Lio/reactivex/subscribers/e;

    .line 24
    invoke-direct {v1, p1, v2}, Lio/reactivex/subscribers/e;-><init>(Lorg/reactivestreams/v;Z)V

    .line 27
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/r;->f:Ljava/util/concurrent/Callable;

    .line 29
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/r;->d:Ljava/util/concurrent/TimeUnit;

    .line 31
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/r;->e:Lio/reactivex/j0;

    .line 33
    invoke-direct/range {v0 .. v6}, Lio/reactivex/internal/operators/flowable/r$b;-><init>(Lorg/reactivestreams/v;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 36
    invoke-virtual {v7, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 39
    return-void

    .line 40
    :cond_0
    move v2, v1

    .line 41
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/r;->e:Lio/reactivex/j0;

    .line 43
    invoke-virtual {v0}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 46
    move-result-object v11

    .line 47
    iget-wide v6, p0, Lio/reactivex/internal/operators/flowable/r;->b:J

    .line 49
    iget-wide v8, p0, Lio/reactivex/internal/operators/flowable/r;->c:J

    .line 51
    cmp-long v0, v6, v8

    .line 53
    if-nez v0, :cond_1

    .line 55
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 57
    new-instance v3, Lio/reactivex/internal/operators/flowable/r$a;

    .line 59
    new-instance v4, Lio/reactivex/subscribers/e;

    .line 61
    invoke-direct {v4, p1, v2}, Lio/reactivex/subscribers/e;-><init>(Lorg/reactivestreams/v;Z)V

    .line 64
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/r;->f:Ljava/util/concurrent/Callable;

    .line 66
    iget-object v8, p0, Lio/reactivex/internal/operators/flowable/r;->d:Ljava/util/concurrent/TimeUnit;

    .line 68
    iget v9, p0, Lio/reactivex/internal/operators/flowable/r;->g:I

    .line 70
    iget-boolean v10, p0, Lio/reactivex/internal/operators/flowable/r;->h:Z

    .line 72
    invoke-direct/range {v3 .. v11}, Lio/reactivex/internal/operators/flowable/r$a;-><init>(Lorg/reactivestreams/v;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;IZLio/reactivex/j0$c;)V

    .line 75
    invoke-virtual {v0, v3}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 78
    return-void

    .line 79
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 81
    new-instance v3, Lio/reactivex/internal/operators/flowable/r$c;

    .line 83
    new-instance v4, Lio/reactivex/subscribers/e;

    .line 85
    invoke-direct {v4, p1, v2}, Lio/reactivex/subscribers/e;-><init>(Lorg/reactivestreams/v;Z)V

    .line 88
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/r;->f:Ljava/util/concurrent/Callable;

    .line 90
    iget-object v10, p0, Lio/reactivex/internal/operators/flowable/r;->d:Ljava/util/concurrent/TimeUnit;

    .line 92
    invoke-direct/range {v3 .. v11}, Lio/reactivex/internal/operators/flowable/r$c;-><init>(Lorg/reactivestreams/v;Ljava/util/concurrent/Callable;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0$c;)V

    .line 95
    invoke-virtual {v0, v3}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 98
    return-void
.end method
