.class public final Lio/reactivex/internal/operators/single/j0;
.super Lio/reactivex/k0;
.source "SingleLift.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "TR;>;"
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

.field final b:Lio/reactivex/p0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/p0<",
            "+TR;-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/q0;Lio/reactivex/p0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/q0<",
            "TT;>;",
            "Lio/reactivex/p0<",
            "+TR;-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/single/j0;->a:Lio/reactivex/q0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/single/j0;->b:Lio/reactivex/p0;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/single/j0;->b:Lio/reactivex/p0;

    .line 3
    invoke-interface {v0, p1}, Lio/reactivex/p0;->a(Lio/reactivex/n0;)Lio/reactivex/n0;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The onLift returned a null SingleObserver"

    .line 9
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    check-cast v0, Lio/reactivex/n0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object p1, p0, Lio/reactivex/internal/operators/single/j0;->a:Lio/reactivex/q0;

    .line 16
    invoke-interface {p1, v0}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 24
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 27
    return-void
.end method
