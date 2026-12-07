.class public final Lio/reactivex/internal/operators/observable/p1;
.super Lio/reactivex/b0;
.source "ObservableInterval.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/p1$a;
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

.field final d:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/b0;-><init>()V

    .line 4
    iput-wide p1, p0, Lio/reactivex/internal/operators/observable/p1;->b:J

    .line 6
    iput-wide p3, p0, Lio/reactivex/internal/operators/observable/p1;->c:J

    .line 8
    iput-object p5, p0, Lio/reactivex/internal/operators/observable/p1;->d:Ljava/util/concurrent/TimeUnit;

    .line 10
    iput-object p6, p0, Lio/reactivex/internal/operators/observable/p1;->a:Lio/reactivex/j0;

    .line 12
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
    new-instance v1, Lio/reactivex/internal/operators/observable/p1$a;

    .line 3
    invoke-direct {v1, p1}, Lio/reactivex/internal/operators/observable/p1$a;-><init>(Lio/reactivex/i0;)V

    .line 6
    invoke-interface {p1, v1}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/p1;->a:Lio/reactivex/j0;

    .line 11
    instance-of p1, v0, Lio/reactivex/internal/schedulers/s;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    invoke-virtual {v0}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 18
    move-result-object v0

    .line 19
    invoke-static {v1, v0}, Lio/reactivex/internal/disposables/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 22
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/p1;->b:J

    .line 24
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/p1;->c:J

    .line 26
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/p1;->d:Ljava/util/concurrent/TimeUnit;

    .line 28
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 31
    return-void

    .line 32
    :cond_0
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/p1;->b:J

    .line 34
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/p1;->c:J

    .line 36
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/p1;->d:Ljava/util/concurrent/TimeUnit;

    .line 38
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0;->h(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 41
    move-result-object p1

    .line 42
    invoke-static {v1, p1}, Lio/reactivex/internal/disposables/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 45
    return-void
.end method
