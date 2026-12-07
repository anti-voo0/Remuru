.class public final Lio/reactivex/internal/operators/observable/h2;
.super Lio/reactivex/observables/a;
.source "ObservablePublishAlt.java"

# interfaces
.implements Lrb/g;
.implements Lio/reactivex/internal/disposables/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/h2$a;,
        Lio/reactivex/internal/operators/observable/h2$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/observables/a<",
        "TT;>;",
        "Lrb/g<",
        "TT;>;",
        "Lio/reactivex/internal/disposables/g;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/g0<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lio/reactivex/internal/operators/observable/h2$b<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/g0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/observables/a;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/h2;->a:Lio/reactivex/g0;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 11
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    return-void
.end method


# virtual methods
.method protected H5(Lio/reactivex/i0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lio/reactivex/internal/operators/observable/h2$b;

    .line 9
    if-nez v0, :cond_1

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/h2$b;

    .line 13
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    invoke-direct {v1, v2}, Lio/reactivex/internal/operators/observable/h2$b;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 18
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :cond_1
    new-instance v1, Lio/reactivex/internal/operators/observable/h2$a;

    .line 30
    invoke-direct {v1, p1, v0}, Lio/reactivex/internal/operators/observable/h2$a;-><init>(Lio/reactivex/i0;Lio/reactivex/internal/operators/observable/h2$b;)V

    .line 33
    invoke-interface {p1, v1}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 36
    invoke-virtual {v0, v1}, Lio/reactivex/internal/operators/observable/h2$b;->a(Lio/reactivex/internal/operators/observable/h2$a;)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_3

    .line 42
    invoke-virtual {v1}, Lio/reactivex/internal/operators/observable/h2$a;->isDisposed()Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 48
    invoke-virtual {v0, v1}, Lio/reactivex/internal/operators/observable/h2$b;->b(Lio/reactivex/internal/operators/observable/h2$a;)V

    .line 51
    :cond_2
    return-void

    .line 52
    :cond_3
    iget-object v0, v0, Lio/reactivex/internal/operators/observable/h2$b;->d:Ljava/lang/Throwable;

    .line 54
    if-eqz v0, :cond_4

    .line 56
    invoke-interface {p1, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 59
    return-void

    .line 60
    :cond_4
    invoke-interface {p1}, Lio/reactivex/i0;->onComplete()V

    .line 63
    return-void
.end method

.method public c(Lio/reactivex/disposables/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    check-cast p1, Lio/reactivex/internal/operators/observable/h2$b;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, p1, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method public l8(Lqb/g;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lio/reactivex/internal/operators/observable/h2$b;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Lio/reactivex/internal/operators/observable/h2$b;->isDisposed()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 17
    :cond_0
    new-instance v1, Lio/reactivex/internal/operators/observable/h2$b;

    .line 19
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    invoke-direct {v1, v2}, Lio/reactivex/internal/operators/observable/h2$b;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 24
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/h2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v0, v1

    .line 34
    :cond_2
    iget-object v1, v0, Lio/reactivex/internal/operators/observable/h2$b;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 36
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    if-nez v1, :cond_3

    .line 43
    iget-object v1, v0, Lio/reactivex/internal/operators/observable/h2$b;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 45
    const/4 v3, 0x1

    .line 46
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_3

    .line 52
    move v2, v3

    .line 53
    :cond_3
    :try_start_0
    invoke-interface {p1, v0}, Lqb/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    if-eqz v2, :cond_4

    .line 58
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/h2;->a:Lio/reactivex/g0;

    .line 60
    invoke-interface {p1, v0}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 63
    :cond_4
    return-void

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 68
    invoke-static {p1}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 71
    move-result-object p1

    .line 72
    throw p1
.end method

.method public source()Lio/reactivex/g0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/g0<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/h2;->a:Lio/reactivex/g0;

    .line 3
    return-object v0
.end method
