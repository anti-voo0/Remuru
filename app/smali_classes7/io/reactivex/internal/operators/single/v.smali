.class public final Lio/reactivex/internal/operators/single/v;
.super Lio/reactivex/k0;
.source "SingleEquals.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/single/v$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/q0<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final b:Lio/reactivex/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/q0<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/q0;Lio/reactivex/q0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/q0<",
            "+TT;>;",
            "Lio/reactivex/q0<",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/single/v;->a:Lio/reactivex/q0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/single/v;->b:Lio/reactivex/q0;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v5, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-direct {v5}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 6
    const/4 v0, 0x0

    .line 7
    filled-new-array {v0, v0}, [Ljava/lang/Object;

    .line 10
    move-result-object v3

    .line 11
    new-instance v2, Lio/reactivex/disposables/b;

    .line 13
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 16
    invoke-interface {p1, v2}, Lio/reactivex/n0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 19
    iget-object v6, p0, Lio/reactivex/internal/operators/single/v;->a:Lio/reactivex/q0;

    .line 21
    new-instance v0, Lio/reactivex/internal/operators/single/v$a;

    .line 23
    const/4 v1, 0x0

    .line 24
    move-object v4, p1

    .line 25
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/single/v$a;-><init>(ILio/reactivex/disposables/b;[Ljava/lang/Object;Lio/reactivex/n0;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 28
    invoke-interface {v6, v0}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 31
    iget-object p1, p0, Lio/reactivex/internal/operators/single/v;->b:Lio/reactivex/q0;

    .line 33
    new-instance v0, Lio/reactivex/internal/operators/single/v$a;

    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/single/v$a;-><init>(ILio/reactivex/disposables/b;[Ljava/lang/Object;Lio/reactivex/n0;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 39
    invoke-interface {p1, v0}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 42
    return-void
.end method
