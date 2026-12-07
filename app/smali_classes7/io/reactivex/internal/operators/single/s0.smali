.class public final Lio/reactivex/internal/operators/single/s0;
.super Lio/reactivex/k0;
.source "SingleTimeout.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/single/s0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/q0<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:J

.field final c:Ljava/util/concurrent/TimeUnit;

.field final d:Lio/reactivex/j0;

.field final e:Lio/reactivex/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/q0<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/q0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Lio/reactivex/q0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/q0<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Lio/reactivex/q0<",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/single/s0;->a:Lio/reactivex/q0;

    .line 6
    iput-wide p2, p0, Lio/reactivex/internal/operators/single/s0;->b:J

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/single/s0;->c:Ljava/util/concurrent/TimeUnit;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/single/s0;->d:Lio/reactivex/j0;

    .line 12
    iput-object p6, p0, Lio/reactivex/internal/operators/single/s0;->e:Lio/reactivex/q0;

    .line 14
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/single/s0$a;

    .line 3
    iget-object v2, p0, Lio/reactivex/internal/operators/single/s0;->e:Lio/reactivex/q0;

    .line 5
    iget-wide v3, p0, Lio/reactivex/internal/operators/single/s0;->b:J

    .line 7
    iget-object v5, p0, Lio/reactivex/internal/operators/single/s0;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    move-object v1, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/single/s0$a;-><init>(Lio/reactivex/n0;Lio/reactivex/q0;JLjava/util/concurrent/TimeUnit;)V

    .line 13
    invoke-interface {v1, v0}, Lio/reactivex/n0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 16
    iget-object p1, v0, Lio/reactivex/internal/operators/single/s0$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    iget-object v1, p0, Lio/reactivex/internal/operators/single/s0;->d:Lio/reactivex/j0;

    .line 20
    iget-wide v2, p0, Lio/reactivex/internal/operators/single/s0;->b:J

    .line 22
    iget-object v4, p0, Lio/reactivex/internal/operators/single/s0;->c:Ljava/util/concurrent/TimeUnit;

    .line 24
    invoke-virtual {v1, v0, v2, v3, v4}, Lio/reactivex/j0;->g(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 27
    move-result-object v1

    .line 28
    invoke-static {p1, v1}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 31
    iget-object p1, p0, Lio/reactivex/internal/operators/single/s0;->a:Lio/reactivex/q0;

    .line 33
    invoke-interface {p1, v0}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 36
    return-void
.end method
