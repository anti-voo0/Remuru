.class public final Lio/reactivex/internal/operators/observable/q1;
.super Lio/reactivex/b0;
.source "ObservableIntervalRange.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/q1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/reactivex/b0<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/j0;

.field final b:J

.field final c:J

.field final d:J

.field final e:J

.field final f:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(JJJJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/b0;-><init>()V

    .line 4
    iput-wide p5, p0, Lio/reactivex/internal/operators/observable/q1;->d:J

    .line 6
    iput-wide p7, p0, Lio/reactivex/internal/operators/observable/q1;->e:J

    .line 8
    iput-object p9, p0, Lio/reactivex/internal/operators/observable/q1;->f:Ljava/util/concurrent/TimeUnit;

    .line 10
    iput-object p10, p0, Lio/reactivex/internal/operators/observable/q1;->a:Lio/reactivex/j0;

    .line 12
    iput-wide p1, p0, Lio/reactivex/internal/operators/observable/q1;->b:J

    .line 14
    iput-wide p3, p0, Lio/reactivex/internal/operators/observable/q1;->c:J

    .line 16
    return-void
.end method


# virtual methods
.method public H5(Lio/reactivex/i0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lio/reactivex/internal/operators/observable/q1$a;

    .line 3
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/q1;->b:J

    .line 5
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/q1;->c:J

    .line 7
    move-object v0, v1

    .line 8
    move-object v1, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/observable/q1$a;-><init>(Lio/reactivex/i0;JJ)V

    .line 12
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 15
    move-object v1, v0

    .line 16
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/q1;->a:Lio/reactivex/j0;

    .line 18
    instance-of p1, v0, Lio/reactivex/internal/schedulers/s;

    .line 20
    if-eqz p1, :cond_0

    .line 22
    invoke-virtual {v0}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 25
    move-result-object v0

    .line 26
    invoke-static {v1, v0}, Lio/reactivex/internal/disposables/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 29
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/q1;->d:J

    .line 31
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/q1;->e:J

    .line 33
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/q1;->f:Ljava/util/concurrent/TimeUnit;

    .line 35
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 38
    return-void

    .line 39
    :cond_0
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/q1;->d:J

    .line 41
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/q1;->e:J

    .line 43
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/q1;->f:Ljava/util/concurrent/TimeUnit;

    .line 45
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0;->h(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {v1, p1}, Lio/reactivex/internal/disposables/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 52
    return-void
.end method
